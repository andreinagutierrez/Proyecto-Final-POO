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
		setBounds(100, 100, 750, 450);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.TRAILING)
				.addComponent(panel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
				.addComponent(scrollPane, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
					.addContainerGap())
		);
		
		table = new JTable(modeloTabla);
		table.setRowSelectionAllowed(true);
		scrollPane.setViewportView(table);
		JLabel lblNewLabel = new JLabel("Listado de Facturas");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
		textFiltro = new JTextField();
		textFiltro.setColumns(10);
		if(Movistar.getClienteActual() != null) {
			textFiltro.setVisible(false);
			String nombreCompleto = Movistar.getClienteActual().getNombre() + " " + Movistar.getClienteActual().getApeliidos();
			cargarFacturas(nombreCompleto);
		}else {
			cargarFacturas("");
		}
		
		JButton btnBuscar = new JButton("Buscar");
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
		if(Movistar.getClienteActual() != null) {
			lblNewLabel_1.setVisible(false);
		}
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(GestionCliente.class.getResource("/images/miniatura.png")));
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
					.addGap(9)
					.addComponent(lblNewLabel_2)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(lblNewLabel)
					.addPreferredGap(ComponentPlacement.RELATED, 187, Short.MAX_VALUE)
					.addComponent(lblNewLabel_1)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(textFiltro, GroupLayout.PREFERRED_SIZE, 203, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(btnBuscar)
					.addGap(15))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addGap(14)
							.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
								.addComponent(textFiltro, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(btnBuscar)
								.addComponent(lblNewLabel_1)
								.addComponent(lblNewLabel)))
						.addGroup(gl_panel.createSequentialGroup()
							.addContainerGap()
							.addComponent(lblNewLabel_2)))
					.addContainerGap(8, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Mostrar Factura");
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
