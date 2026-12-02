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

public class GestionCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textFiltro;
	private JTable table;
	private DefaultTableModel modeloTabla;
	private ArrayList<Cliente> clientesMostrados = new ArrayList<>();

	/**
	 * Create the dialog.
	 */
	public GestionCliente() {
		modeloTabla = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloTabla.addColumn("C\u00e9dula");
		modeloTabla.addColumn("Nombre");
		modeloTabla.addColumn("Apellidos");
		modeloTabla.addColumn("Deuda");
		modeloTabla.addColumn("Estado");
		setTitle("Gesti\u00F3n de Clientes");
		setBounds(100, 100, 752, 541);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.TRAILING)
				.addComponent(panel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 722, Short.MAX_VALUE)
				.addComponent(scrollPane, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 722, Short.MAX_VALUE)
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 76, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 337, Short.MAX_VALUE)
					.addContainerGap())
		);
		
		table = new JTable(modeloTabla);
		table.setRowSelectionAllowed(true);
		scrollPane.setViewportView(table);
		JLabel lblNewLabel = new JLabel("Listado de Clientes");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBounds(90, 15, 173, 41);
		lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		textFiltro = new JTextField();
		textFiltro.setBounds(426, 17, 203, 22);
		textFiltro.setColumns(10);
		cargarClientes("");
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(636, 16, 71, 25);
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String filtro = textFiltro.getText().trim().toLowerCase();
				cargarClientes(filtro);
			}
		});
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setBounds(371, 20, 50, 16);
		panel.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(11, 15, 67, 48);
		lblNewLabel_2.setIcon(new ImageIcon(GestionCliente.class.getResource("/images/movistar_Blanco.png")));
		panel.add(lblNewLabel_2);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		panel.add(textFiltro);
		panel.add(btnBuscar);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Mostrar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						mostrarCliente();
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
	private void mostrarCliente() {
		int fila = table.getSelectedRow();
		if (fila < 0 || fila >= clientesMostrados.size()) {
			javax.swing.JOptionPane.showMessageDialog(
				this,
				"Selecciona un cliente en la tabla.",
				"Aviso",
				javax.swing.JOptionPane.WARNING_MESSAGE
			);
			return;
		}
		Cliente seleccionado = clientesMostrados.get(fila);
		DetalleCliente detalle = new DetalleCliente(this, seleccionado);
		detalle.setLocationRelativeTo(null);
		detalle.setModal(true);
		detalle.setVisible(true);
		cargarClientes("");
	}
	private void cargarClientes(String filtro) {
		modeloTabla.setRowCount(0);
		clientesMostrados.clear();
		String texto = filtro.toLowerCase();

		for (Cliente c : Movistar.getInstance().getLosClientes()) {
			String nombreCompleto = (c.getNombre() + " " + c.getApeliidos()).toLowerCase();
			if (texto.isEmpty() || nombreCompleto.contains(texto) || c.getNombre().toLowerCase().contains(texto)) {
				clientesMostrados.add(c);
				modeloTabla.addRow(new Object[] {
					c.getCedula(),
					c.getNombre(),
					c.getApeliidos(),
					c.getDeuda(),
					c.isContratoActivo() ? "Activo" : "Inactivo"
				});
			}
		}
	}
}
