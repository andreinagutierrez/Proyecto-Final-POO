package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Calendar;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cliente;
import logico.Movistar;

public class GenerarSeleccionFacturas extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textFiltro;
	private JTable table;
	private DefaultTableModel modeloTabla;
	private ArrayList<Cliente> clientesMostrados = new ArrayList<>();

	public GenerarSeleccionFacturas() {
		modeloTabla = new DefaultTableModel() {
			@Override
			public Class<?> getColumnClass(int columnIndex) {
				if (columnIndex == 0) {
					return Boolean.class; 
				}
				return super.getColumnClass(columnIndex);
			}

			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 0;
			}
		};
		modeloTabla.addColumn("Seleccionar");
		modeloTabla.addColumn("C\u00e9dula");
		modeloTabla.addColumn("Nombre");
		modeloTabla.addColumn("Apellidos");
		modeloTabla.addColumn("Deuda");
		modeloTabla.addColumn("Estado");

		setTitle("Generar Facturas por Selecci\u00f3n");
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
		table.getColumnModel().getColumn(0).setMaxWidth(85);
		scrollPane.setViewportView(table);

		JLabel lblNewLabel = new JLabel("Generar Facturas");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));

		textFiltro = new JTextField();
		textFiltro.setColumns(10);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String filtro = textFiltro.getText().trim().toLowerCase();
				cargarClientes(filtro);
			}
		});

		JLabel lblNewLabel_1 = new JLabel("Cliente:");

		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(GenerarSeleccionFacturas.class.getResource("/images/miniatura.png")));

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

		cargarClientes("");

		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			
			JButton btnMarcarTodos = new JButton("Marcar / Desmarcar Todos");
			btnMarcarTodos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					boolean hayDesmarcados = false;
					for (int i = 0; i < modeloTabla.getRowCount(); i++) {
						if (!Boolean.TRUE.equals(modeloTabla.getValueAt(i, 0))) {
							hayDesmarcados = true;
							break;
						}
					}
					for (int i = 0; i < modeloTabla.getRowCount(); i++) {
						modeloTabla.setValueAt(hayDesmarcados, i, 0);
					}
				}
			});
			buttonPane.add(btnMarcarTodos);

			{
				JButton okButton = new JButton("Generar Seleccionados");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						generarFacturasSeleccionados();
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

	private void generarFacturasSeleccionados() {
		ArrayList<Cliente> elegidos = new ArrayList<>();
		for (int i = 0; i < modeloTabla.getRowCount(); i++) {
			Boolean seleccionado = (Boolean) modeloTabla.getValueAt(i, 0);
			if (Boolean.TRUE.equals(seleccionado)) {
				elegidos.add(clientesMostrados.get(i));
			}
		}

		if (elegidos.isEmpty()) {
			JOptionPane.showMessageDialog(
				this,
				"Marca al menos un cliente en la tabla.",
				"Aviso",
				JOptionPane.WARNING_MESSAGE
			);
			return;
		}

		if (Movistar.getUsuarioActual() == null) {
			JOptionPane.showMessageDialog(
				this,
				"No hay una sesi\u00f3n de empleado activa.",
				"Aviso",
				JOptionPane.WARNING_MESSAGE
			);
			return;
		}

		int opcion = JOptionPane.showConfirmDialog(
			this,
			"Se generar\u00e1n las facturas para " + elegidos.size() + " cliente(s) marcado(s).\n\n"
			+ "Aviso: Esta acci\u00f3n puede desactivar contratos.\n\n"
			+ "\u00bfDesea continuar?",
			"Confirmar",
			JOptionPane.YES_NO_OPTION
		);

		if (opcion == JOptionPane.YES_OPTION) {
			int idVendedor = Movistar.getUsuarioActual().getId();
			int generadas = 0;

			for (Cliente c : elegidos) {
				if (Movistar.getInstance().generarFactura(c.getId(), idVendedor) != null) {
					generadas++;
				}
			}

			Movistar.getInstance().guardarDatos();
			JOptionPane.showMessageDialog(
				this,
				"Proceso completado. Facturas generadas: " + generadas,
				"Facturaci\u00f3n",
				JOptionPane.INFORMATION_MESSAGE
			);
			cargarClientes(textFiltro.getText().trim().toLowerCase());
		}
	}

	private void cargarClientes(String filtro) {
		modeloTabla.setRowCount(0);
		clientesMostrados.clear();
		String texto = filtro.toLowerCase();

		Calendar hoy = Calendar.getInstance();
		int mes = hoy.get(Calendar.MONTH) + 1;
		int anio = hoy.get(Calendar.YEAR);

		for (Cliente c : Movistar.getInstance().getLosClientes()) {
			if (!c.isContratoActivo() || c.getPlanesContratados().isEmpty()) {
				continue;
			}
			if (Movistar.getInstance().buscarFacturaClienteMes(c.getId(), mes, anio) != null) {
				continue;
			}

			String nombreCompleto = (c.getNombre() + " " + c.getApeliidos()).toLowerCase();
			String cedula = c.getCedula() != null ? c.getCedula().toLowerCase() : "";

			if (texto.isEmpty() || nombreCompleto.contains(texto) || cedula.contains(texto)) {
				clientesMostrados.add(c);
				modeloTabla.addRow(new Object[] {
					false,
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