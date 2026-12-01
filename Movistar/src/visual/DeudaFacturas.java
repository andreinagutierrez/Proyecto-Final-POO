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
		setBounds(100, 100, 450, 361);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		
		JLabel lblNewLabel_2 = new JLabel("Deuda Total:");
		
		textField = new JTextField();
		textField.setEditable(false);
		textField.setColumns(10);
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(panel, GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
				.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(lblNewLabel_2)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(textField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(224))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 52, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 193, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_2)
						.addComponent(textField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		
		table = new JTable(modeloTabla);
		scrollPane.setViewportView(table);
		double deuda = mostrarFacturas();
		textField.setText(String.valueOf(deuda));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(DeudaFacturas.class.getResource("/images/miniatura.png")));
		
		JLabel lblNewLabel_1 = new JLabel("Facturas Pendientes");
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(lblNewLabel_1)
					.addContainerGap(313, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel)
					.addContainerGap(14, Short.MAX_VALUE))
				.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
					.addContainerGap(17, Short.MAX_VALUE)
					.addComponent(lblNewLabel_1)
					.addGap(15))
		);
		panel.setLayout(gl_panel);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				
				JButton btnNewButton = new JButton("Mostrar");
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
