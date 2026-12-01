package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Cliente;
import logico.Movistar;
import logico.Plan;

import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class DetalleCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Cliente cliente;
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textCedula;
	private JTextField textTelefono;
	private JTextField textUsuario;
	private JPasswordField passwordField;
	private JTable tableDispo;
	private JTable tableContratados;
	private DefaultTableModel modeloContratados;
	private DefaultTableModel modeloDisponibles;
	private ArrayList<Plan> contratadosVista = new ArrayList<>();
	private ArrayList<Plan> disponiblesVista = new ArrayList<>();
	 
	public DetalleCliente(java.awt.Window owner, Cliente cliente) {
		
		super(owner);
		setModal(true);
		setLocationRelativeTo(owner);
		modeloContratados = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloContratados.addColumn("ID");
		modeloContratados.addColumn("Nombre");
		modeloContratados.addColumn("Precio");
		modeloDisponibles = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloDisponibles.addColumn("ID");
		modeloDisponibles.addColumn("Nombre");
		modeloDisponibles.addColumn("Precio");
		setTitle("Detalle Cliente");
		this.cliente = cliente;
		setBounds(100, 100, 824, 490);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JScrollPane scrollPane = new JScrollPane();
		
		JLabel lblNewLabel = new JLabel("Planes Contratados");
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblPlanesDisponibles = new JLabel("Planes Disponibles");
		lblPlanesDisponibles.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		
		JButton btnQuitar = new JButton(">");
		btnQuitar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tableContratados.getSelectedRow();
				if(fila == -1) {
					javax.swing.JOptionPane.showMessageDialog(
							DetalleCliente.this,
							"Selecciona un plan para Eliminar."
						);
						return;
				}
				Plan selec = contratadosVista.remove(fila);
				modeloContratados.removeRow(fila);
				disponiblesVista.add(selec);
				modeloDisponibles.addRow(new Object[] {selec.getId(), selec.getNombre(), selec.calcularPrecio()});
			}
		});
		
		JButton btnAgregar = new JButton("<");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int fila = tableDispo.getSelectedRow();
				if(fila == -1) {
					javax.swing.JOptionPane.showMessageDialog(
							DetalleCliente.this,
							"Selecciona un plan para Agregar."
						);
						return;
				}
				Plan selec = disponiblesVista.remove(fila);
				modeloDisponibles.removeRow(fila);
				contratadosVista.add(selec);
				modeloContratados.addRow(new Object[] {selec.getId(), selec.getNombre(), selec.calcularPrecio()});
			}
		});
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 298, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 186, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblNewLabel))
					.addGap(18)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(btnAgregar, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnQuitar, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(lblPlanesDisponibles, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
						.addComponent(scrollPane_1, GroupLayout.PREFERRED_SIZE, 186, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPanel.createSequentialGroup()
									.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
										.addComponent(lblNewLabel)
										.addComponent(lblPlanesDisponibles, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE))
									.addPreferredGap(ComponentPlacement.RELATED)
									.addGroup(gl_contentPanel.createParallelGroup(Alignment.TRAILING)
										.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 409, Short.MAX_VALUE)
										.addComponent(scrollPane_1, GroupLayout.PREFERRED_SIZE, 374, GroupLayout.PREFERRED_SIZE)))
								.addComponent(panel, GroupLayout.PREFERRED_SIZE, 397, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(176)
							.addComponent(btnQuitar)
							.addGap(18)
							.addComponent(btnAgregar)))
					.addContainerGap())
		);
		
		tableContratados = new JTable(modeloContratados);
		scrollPane.setViewportView(tableContratados);
		
		tableDispo = new JTable(modeloDisponibles);
		scrollPane_1.setViewportView(tableDispo);
		
		JLabel lblNewLabel_1 = new JLabel("Datos Cliente");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblNombre = new JLabel("Nombre");
		
		textNombre = new JTextField();
		textNombre.setColumns(10);
		
		JLabel lblApellido = new JLabel("Apellido");
		
		textApellido = new JTextField();
		textApellido.setColumns(10);
		
		JLabel lblCdula = new JLabel("C\u00E9dula");
		
		textCedula = new JTextField();
		textCedula.setEditable(false);
		textCedula.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Tel\u00E9fono");
		
		textTelefono = new JTextField();
		textTelefono.setColumns(10);
		
		JLabel lblDatosUsuario = new JLabel("Datos Usuario");
		lblDatosUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblUsuari = new JLabel("Usuario");
		
		textUsuario = new JTextField();
		textUsuario.setColumns(10);
		
		JLabel lblContrasea = new JLabel("Contrase\u00F1a");
		
		passwordField = new JPasswordField();
		textNombre.setText(cliente.getNombre());
		textApellido.setText(cliente.getApeliidos());
		textCedula.setText(cliente.getCedula());
		textTelefono.setText(cliente.getTelefono());
		textUsuario.setText(cliente.getUsuario());
		passwordField.setText(cliente.getClave());
		
		JButton btnNewButton;
		if(cliente.isContratoActivo()) {
		btnNewButton = new JButton("Desactivar Contrato");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int opcion = JOptionPane.showConfirmDialog(
					DetalleCliente.this,
					"¿Seguro que deseas desactivar el contrato de este cliente?",
					"Confirmar desactivación",
					JOptionPane.YES_NO_OPTION
				);

				if (opcion == JOptionPane.YES_OPTION) {
					Movistar.getInstance().cancelarContrato(cliente.getId());
					Movistar.getInstance().guardarDatos();
					JOptionPane.showMessageDialog(
						DetalleCliente.this,
						"Cliente desactivado.",
						"Listo",
						JOptionPane.INFORMATION_MESSAGE
					);
					dispose();
				}
			}
		});
		}else {
			btnNewButton = new JButton("Activar Contrato");
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					int opcion = JOptionPane.showConfirmDialog(
						DetalleCliente.this,
						"¿Seguro que deseas activar el contrato de este cliente?",
						"Confirmar activacion",
						JOptionPane.YES_NO_OPTION
					);

					if(opcion != JOptionPane.YES_OPTION) {
						return;
					}
					if (Movistar.getInstance().renovarContrato(cliente.getId())) {
						Movistar.getInstance().guardarDatos();
						JOptionPane.showMessageDialog(
							DetalleCliente.this,
							"Cliente activado.",
							"Listo",
							JOptionPane.INFORMATION_MESSAGE
						);
						dispose();
					}
					else {
						JOptionPane.showMessageDialog(
								DetalleCliente.this,
								"El cliente no puede ser activado, debe 2 o mas facturas.",
								"Error",
								JOptionPane.WARNING_MESSAGE
							);
							dispose();
					}
				}
			});
		}
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING, false)
						.addComponent(lblNewLabel_1)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(lblNombre, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
							.addGap(53)
							.addComponent(lblApellido, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textApellido, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel.createSequentialGroup()
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(textCedula, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblCdula, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(lblTelefono, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
								.addComponent(textTelefono, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
						.addComponent(lblDatosUsuario, GroupLayout.PREFERRED_SIZE, 146, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(lblUsuari, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
							.addGap(52)
							.addComponent(lblContrasea, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(textUsuario, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(passwordField)))
					.addContainerGap(22, Short.MAX_VALUE))
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap(177, Short.MAX_VALUE)
					.addComponent(btnNewButton))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel_1)
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNombre)
						.addComponent(lblApellido))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textApellido, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(34)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCdula)
						.addComponent(lblTelefono))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textCedula, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textTelefono, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(40)
					.addComponent(lblDatosUsuario)
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblUsuari)
						.addComponent(lblContrasea))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textUsuario, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
					.addComponent(btnNewButton))
		);
		panel.setLayout(gl_panel);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Guardar Todo");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(Movistar.getInstance().existeUsuario(textUsuario.getText(), cliente, null)) {
							javax.swing.JOptionPane.showMessageDialog(
									DetalleCliente.this,
									"El usuario ya existe. Intenta con otro.",
									"Usuario Existente",
									javax.swing.JOptionPane.WARNING_MESSAGE
								);
							return;
						}
						if (guardarDatosPersonales()) {
							guardarPlanes();
							Movistar.getInstance().guardarDatos();
							javax.swing.JOptionPane.showMessageDialog(
								DetalleCliente.this,
								"Datos guardados correctamente.",
								"Guardado",
								javax.swing.JOptionPane.INFORMATION_MESSAGE
							);
							dispose();
						}
					
						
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
		
		cargarTablas(cliente);
		
	}
	private boolean guardarDatosPersonales() {
		String nombre = textNombre.getText().trim();
		String apellido = textApellido.getText().trim();
		String telefono = textTelefono.getText().trim();
		String usuario = textUsuario.getText().trim();
		String clave = new String(passwordField.getPassword()).trim();

		if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
			javax.swing.JOptionPane.showMessageDialog(
				DetalleCliente.this,
				"Completa todos los campos antes de guardar.",
				"Campos vacíos",
				javax.swing.JOptionPane.WARNING_MESSAGE
			);
			return false;
		}

		cliente.setNombre(nombre);
		cliente.setApeliidos(apellido);
		cliente.setTelefono(telefono);
		cliente.setUsuario(usuario);
		cliente.setClave(clave);
		return true;
	}

	private void guardarPlanes() {
		cliente.getPlanesContratados().clear();
		cliente.getPlanesContratados().addAll(contratadosVista);
	}

	private void cargarTablas(Cliente cliente) {
		modeloContratados.setRowCount(0);
		modeloDisponibles.setRowCount(0);
		contratadosVista.clear();
		disponiblesVista.clear();

		ArrayList<Plan> contratados = cliente.getPlanesContratados();
		ArrayList<Plan> todosLosPlanes = Movistar.getInstance().getLosPlanes();

		for (Plan p : contratados) {
			contratadosVista.add(p);
			modeloContratados.addRow(new Object[]{
					p.getId(),
				p.getNombre(),
				p.calcularPrecio()
			});
		}

		for (Plan p : todosLosPlanes) {
			if (!contratados.contains(p)) {
				disponiblesVista.add(p);
				modeloDisponibles.addRow(new Object[]{
					p.getId(),
					p.getNombre(),
					p.calcularPrecio()
				});
			}
		}
	}
}
