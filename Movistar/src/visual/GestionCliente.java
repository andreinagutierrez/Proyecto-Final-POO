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
		panel.setBounds(5, 5, 724, 76);
		panel.setBackground(SystemColor.textHighlight);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(5, 99, 724, 337);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		
		table = new JTable(modeloTabla);
		table.setRowSelectionAllowed(true);
		scrollPane.setViewportView(table);
		JLabel lblNewLabel = new JLabel("Listado de Clientes");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBounds(90, 15, 173, 41);
		lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		textFiltro = new JTextField();
		textFiltro.setBounds(388, 25, 203, 27);
		textFiltro.setColumns(10);
		cargarClientes("");
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(SystemColor.activeCaption);
		btnBuscar.setForeground(SystemColor.text);
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnBuscar.setBounds(607, 24, 84, 29);
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String filtro = textFiltro.getText().trim().toLowerCase();
				cargarClientes(filtro);
			}
		});
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(320, 29, 80, 16);
		panel.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(11, 15, 67, 48);
		lblNewLabel_2.setIcon(new ImageIcon(GestionCliente.class.getResource("/images/movistar_Blanco.png")));
		panel.add(lblNewLabel_2);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		panel.add(textFiltro);
		panel.add(btnBuscar);
		contentPanel.add(panel);
		contentPanel.add(scrollPane);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Mostrar");
				okButton.setForeground(SystemColor.text);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.setBackground(SystemColor.textHighlight);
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
				cancelButton.setBackground(Color.RED);
				cancelButton.setForeground(SystemColor.text);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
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
