package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cliente;
import logico.Factura;
import logico.Movistar;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JRadioButton;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class ListarFacturas extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textFiltro;
	private JTable table;
	private DefaultTableModel modeloTabla;
	private ArrayList<Factura> facturasMostradas = new ArrayList<>();

	/**
	 * Create the dialog.
	 */
	public ListarFacturas() {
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
		modeloTabla.addColumn("Cliente");
		modeloTabla.addColumn("Vendedor");
		modeloTabla.addColumn("Sucursal");
		modeloTabla.addColumn("Monto");
		modeloTabla.addColumn("Estado");
		setTitle("Listado de Facturas");
		setBounds(100, 100, 751, 510);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(3, 0, 734, 81);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(5, 106, 723, 299);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		
		table = new JTable(modeloTabla);
		table.setRowSelectionAllowed(true);
		scrollPane.setViewportView(table);
		JLabel lblNewLabel = new JLabel("Listado de Facturas");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBounds(79, 26, 185, 35);
		lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		textFiltro = new JTextField();
		textFiltro.setBounds(402, 29, 203, 24);
		textFiltro.setColumns(10);
		if(Movistar.getClienteActual() != null) {
			textFiltro.setVisible(false);
			String nombreCompleto = Movistar.getClienteActual().getNombre() + " " + Movistar.getClienteActual().getApeliidos();
			cargarFacturas(nombreCompleto);
		}else {
			cargarFacturas("");
		}
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(SystemColor.activeCaption);
		btnBuscar.setForeground(SystemColor.text);
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnBuscar.setBounds(617, 29, 87, 25);
		if(Movistar.getClienteActual() != null) {
			btnBuscar.setEnabled(false);
			btnBuscar.setVisible(false);
		}else {
			btnBuscar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					String filtro = textFiltro.getText().trim().toLowerCase();
					cargarFacturas(filtro);
				}
			});
		}
		
		JLabel lblNewLabel_1 = new JLabel("Cliente:");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(340, 34, 69, 16);
		if(Movistar.getClienteActual() != null) {
			lblNewLabel_1.setVisible(false);
		}
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(11, 15, 64, 64);
		lblNewLabel_2.setIcon(new ImageIcon(ListarFacturas.class.getResource("/images/movistar_Blanco.png")));
		contentPanel.add(panel);
		panel.setLayout(null);
		panel.add(lblNewLabel_2);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		panel.add(textFiltro);
		panel.add(btnBuscar);
		contentPanel.add(scrollPane);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Mostrar Factura");
				okButton.setForeground(SystemColor.text);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.setBackground(SystemColor.textHighlight);
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						mostrarFactura();
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setBackground(Color.RED);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.setForeground(SystemColor.text);
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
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
		if(Movistar.getClienteActual() != null) {
			textFiltro.setVisible(false);
			String nombreCompleto = Movistar.getClienteActual().getNombre() + " " + Movistar.getClienteActual().getApeliidos();
			cargarFacturas(nombreCompleto);
		}else {
			cargarFacturas("");
		}
	}
	private void cargarFacturas(String filtro) {
		modeloTabla.setRowCount(0);
		facturasMostradas.clear();
		String texto = filtro.toLowerCase();

		for (Factura c : Movistar.getInstance().getLasFacturas()) {
			String nombreCompleto = (c.getCliente().getNombre() + " " + c.getCliente().getApeliidos()).toLowerCase();
			if (texto.isEmpty() || nombreCompleto.contains(texto) || c.getCliente().getNombre().toLowerCase().contains(texto)) {
				facturasMostradas.add(c);
				String estadoTexto;
				if (c.isPagada()) {
					estadoTexto = "Pagada";
				} else if (c.isVencida()) {
					estadoTexto = "Vencida";
				} else {
					estadoTexto = "Pendiente";
				}
				modeloTabla.addRow(new Object[] {
					c.getId(),
					c.getCliente().getNombre() + " " + c.getCliente().getApeliidos() ,
					c.getVendedor().getNombre(),
					c.getSucursal(),
					c.getMontoTotal(),
					estadoTexto
				});
			}
		}
	}
}
