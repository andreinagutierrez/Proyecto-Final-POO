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
import java.awt.SystemColor;
import java.awt.Color;

public class DetalleCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Cliente cliente;
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textCedula;
	private JTextField textTelefono;
	private JTextField textUsuario;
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
		setBounds(100, 100, 837, 645);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(327, 125, 186, 406);
		
		JLabel lblNewLabel = new JLabel("Planes Contratados");
		lblNewLabel.setBounds(327, 99, 137, 19);
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.window);
		panel.setBounds(17, 102, 298, 358);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblPlanesDisponibles = new JLabel("Planes Disponibles");
		lblPlanesDisponibles.setBounds(600, 95, 140, 17);
		lblPlanesDisponibles.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(600, 125, 186, 406);
		
		JButton btnQuitar = new JButton(">");
		btnQuitar.setBackground(SystemColor.textHighlight);
		btnQuitar.setForeground(Color.WHITE);
		btnQuitar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnQuitar.setBounds(531, 262, 57, 25);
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
		btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnAgregar.setForeground(SystemColor.window);
		btnAgregar.setBackground(SystemColor.textHighlight);
		btnAgregar.setBounds(531, 305, 57, 25);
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
				if(!cliente.isContratoActivo()) {
					javax.swing.JOptionPane.showMessageDialog(
							DetalleCliente.this,
							"El Cliente est\u00e1 desactivado. No se le pueden agregar Planes."
						);
						return;
				}
				Plan selec = disponiblesVista.remove(fila);
				modeloDisponibles.removeRow(fila);
				contratadosVista.add(selec);
				modeloContratados.addRow(new Object[] {selec.getId(), selec.getNombre(), selec.calcularPrecio()});
			}
		});
		
		tableContratados = new JTable(modeloContratados);
		scrollPane.setViewportView(tableContratados);
		
		tableDispo = new JTable(modeloDisponibles);
		scrollPane_1.setViewportView(tableDispo);
		
		JLabel lblNewLabel_1 = new JLabel("Datos Cliente");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setBounds(14, 0, 94, 34);
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNombre.setBounds(14, 52, 85, 16);
		
		textNombre = new JTextField();
		textNombre.setBounds(14, 75, 116, 25);
		textNombre.setColumns(10);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblApellido.setBounds(152, 52, 85, 16);
		
		textApellido = new JTextField();
		textApellido.setBounds(152, 75, 123, 25);
		textApellido.setColumns(10);
		
		JLabel lblCdula = new JLabel("C\u00E9dula");
		lblCdula.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCdula.setBounds(14, 131, 85, 16);
		
		textCedula = new JTextField();
		textCedula.setBounds(14, 154, 116, 22);
		textCedula.setEditable(false);
		textCedula.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Tel\u00E9fono");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTelefono.setBounds(152, 131, 85, 16);
		
		textTelefono = new JTextField();
		textTelefono.setBounds(152, 154, 123, 22);
		textTelefono.setColumns(10);
		
		JLabel lblUsuari = new JLabel("Usuario");
		lblUsuari.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblUsuari.setBounds(14, 262, 85, 16);
		textUsuario = new JTextField();
		textUsuario.setBounds(14, 291, 188, 22);
		textUsuario.setColumns(10);
		textUsuario.setEditable(false);
		contentPanel.setLayout(null);
		contentPanel.add(panel);
		panel.setLayout(null);
		panel.add(lblNewLabel_1);
		panel.add(lblNombre);
		panel.add(lblApellido);
		panel.add(textNombre);
		panel.add(textApellido);
		panel.add(textCedula);
		panel.add(lblCdula);
		panel.add(lblTelefono);
		panel.add(textTelefono);
		panel.add(lblUsuari);
		panel.add(textUsuario);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlight);
		panel_2.setBounds(0, 0, 296, 39);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(SystemColor.textHighlight);
		panel_3.setBounds(0, 209, 296, 39);
		panel.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblDatosUsuario = new JLabel("Datos Usuario");
		lblDatosUsuario.setForeground(SystemColor.textHighlightText);
		lblDatosUsuario.setBounds(12, 0, 98, 32);
		panel_3.add(lblDatosUsuario);
		lblDatosUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		contentPanel.add(scrollPane);
		contentPanel.add(lblNewLabel);
		contentPanel.add(btnAgregar);
		contentPanel.add(btnQuitar);
		contentPanel.add(lblPlanesDisponibles);
		contentPanel.add(scrollPane_1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.textHighlight);
		panel_1.setBounds(0, 0, 809, 76);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Detalles del Cliente");
		lblNewLabel_2.setForeground(SystemColor.text);
		lblNewLabel_2.setFont(new Font("Microsoft YaHei", Font.BOLD, 17));
		lblNewLabel_2.setBounds(12, 13, 249, 50);
		panel_1.add(lblNewLabel_2);
		
				
				JButton btnNewButton = new JButton("Desactivar Contrato");
				btnNewButton.setForeground(Color.WHITE);
				btnNewButton.setBounds(17, 491, 202, 40);
				contentPanel.add(btnNewButton);
				btnNewButton.setBackground(Color.RED);
				btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				btnNewButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if (cliente.isContratoActivo()) {
							int opcion = JOptionPane.showConfirmDialog(
								DetalleCliente.this,
								"\u00bfSeguro que deseas desactivar el contrato de este cliente?",
								"Confirmar desactivaci\u00f3n",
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
						} else {
							int opcion = JOptionPane.showConfirmDialog(
								DetalleCliente.this,
								"\u00bfSeguro que deseas activar el contrato de este cliente?",
								"Confirmar activaci\u00f3n",
								JOptionPane.YES_NO_OPTION
							);

							if (opcion != JOptionPane.YES_OPTION) {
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
							} else {
								JOptionPane.showMessageDialog(
									DetalleCliente.this,
									"El cliente no puede ser activado, debe 3 o m\u00e1s facturas.",
									"Error",
									JOptionPane.WARNING_MESSAGE
								);
								dispose();
							}
						}
					}
				});
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Guardar Todo");
				okButton.setBackground(SystemColor.textHighlight);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.setForeground(Color.WHITE);
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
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
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.setBackground(Color.RED);
				cancelButton.setForeground(SystemColor.window);
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		
		if (cliente != null) {
			cargarDatosCliente(cliente, btnNewButton);
			cargarTablas(cliente);
		}

		
	}
	private void cargarDatosCliente(Cliente cliente, JButton btnContrato) {
		textNombre.setText(cliente.getNombre());
		textApellido.setText(cliente.getApeliidos());
		textCedula.setText(cliente.getCedula());
		textTelefono.setText(cliente.getTelefono());
		textUsuario.setText(cliente.getUsuario());

		if (cliente.isContratoActivo()) {
			btnContrato.setText("Desactivar Contrato");
		} else {
			btnContrato.setText("Activar Contrato");
		}
	}

	
	private boolean guardarDatosPersonales() {
		String nombre = textNombre.getText().trim();
		String apellido = textApellido.getText().trim();
		String telefono = textTelefono.getText().trim();

		if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty()) {
			javax.swing.JOptionPane.showMessageDialog(
				DetalleCliente.this,
				"Completa todos los campos antes de guardar.",
				"Campos vac\u00edos",
				javax.swing.JOptionPane.WARNING_MESSAGE
			);
			return false;
		}

		cliente.setNombre(nombre);
		cliente.setApeliidos(apellido);
		cliente.setTelefono(telefono);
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
