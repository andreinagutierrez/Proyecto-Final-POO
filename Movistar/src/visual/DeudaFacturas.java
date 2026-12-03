package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cliente;
import logico.Factura;
import logico.Movistar;

import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import java.awt.SystemColor;
import java.awt.Font;
import java.awt.Color;

public class DeudaFacturas extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private JTextField textField;
	private DefaultTableModel modeloTabla;
	private ArrayList<Factura> facturasMostradas = new ArrayList<>();

	/**
	 * Create the dialog.
	 */
	public DeudaFacturas() {
		for(Factura refresh: Movistar.getInstance().getLasFacturas()) {
			refresh.actualizarVencimiento(null);
		}
		modeloTabla = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloTabla.addColumn("ID");
		modeloTabla.addColumn("Vendedor");
		modeloTabla.addColumn("Sucursal");
		modeloTabla.addColumn("Monto");
		modeloTabla.addColumn("Estado");
		setTitle("Mi Deuda");
		setBounds(100, 100, 461, 415);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBounds(5, 5, 433, 52);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(5, 64, 433, 201);
		
		JLabel lblNewLabel_2 = new JLabel("Deuda Total:");
		lblNewLabel_2.setBounds(5, 291, 88, 17);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		
		textField = new JTextField();
		textField.setBackground(Color.WHITE);
		textField.setBounds(98, 286, 116, 29);
		textField.setEditable(false);
		textField.setColumns(10);
		
		table = new JTable(modeloTabla);
		scrollPane.setViewportView(table);
		double deuda = mostrarFacturas();
		textField.setText(String.valueOf(deuda));
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(14, 0, 69, 52);
		lblNewLabel.setIcon(new ImageIcon(DeudaFacturas.class.getResource("/images/movistar_Blanco.png")));
		
		JLabel lblNewLabel_1 = new JLabel("Facturas Pendientes");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(86, 0, 163, 52);
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		contentPanel.add(panel);
		contentPanel.add(scrollPane);
		contentPanel.add(lblNewLabel_2);
		contentPanel.add(textField);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setBackground(Color.RED);
				cancelButton.setForeground(Color.WHITE);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				
				JButton btnNewButton = new JButton("Mostrar");
				btnNewButton.setForeground(SystemColor.text);
				btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				btnNewButton.setBackground(SystemColor.textHighlight);
				btnNewButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						mostrarFactura();
					}
				});
				buttonPane.add(btnNewButton);
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	private void mostrarFactura() {
		int fila = table.getSelectedRow();
		if (fila < 0 || fila >= facturasMostradas.size()) {
			javax.swing.JOptionPane.showMessageDialog(
				this,
				"Selecciona una factura en la tabla.",
				"Aviso",
				javax.swing.JOptionPane.WARNING_MESSAGE
			);
			return;
		}
		Factura seleccionado = facturasMostradas.get(fila);
		DetalleFactura detalle = new DetalleFactura(this, seleccionado);
		detalle.setLocationRelativeTo(null);
		detalle.setModal(true);
		detalle.setVisible(true);
		
	}
	private double mostrarFacturas() {
		double deuda = 0.0;
		facturasMostradas.clear();
		Cliente cliente = Movistar.getClienteActual();
		for(Factura f: Movistar.getInstance().getLasFacturas()) {
			if(f.getCliente() == cliente && !f.isPagada()) {
				facturasMostradas.add(f);
				deuda += f.getMontoTotal();
				String estadoTexto;
				if (f.isPagada()) {
					estadoTexto = "Pagada";
				} else if (f.isVencida()) {
					estadoTexto = "Vencida";
				} else {
					estadoTexto = "Pendiente";
				}
				modeloTabla.addRow(new Object[] {
						f.getId(),
						f.getVendedor().getNombre(),
						f.getSucursal(),
						f.getMontoTotal(),
						estadoTexto
					});
			}
		}
		return deuda;
	}
}
