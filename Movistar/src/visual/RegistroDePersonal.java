package visual;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Administrativo;
import logico.Comercial;
import logico.Movistar;
import logico.Personal;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import javax.swing.border.TitledBorder;
import java.awt.Color;

public class RegistroDePersonal extends JFrame {

	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtCedula;
	private JTextField txtCorreo;
	private JRadioButton rdtbnComercial;
	private JRadioButton rdbtnAdm;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtDepartamento;
	private JComboBox<String> cbxZona;
	private JComboBox<String> cbxZona_1;
	private JComboBox<String> cbxCargo;
	private JComboBox<String> cbxCargo_1;

	/**
	 * Create the frame.
	 */
	public RegistroDePersonal() {
		setTitle("Registrar Personal");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 579, 633);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.inactiveCaptionBorder);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel_2 = new JLabel("Nombre");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_2.setBounds(36, 148, 69, 14);
		contentPane.add(lblNewLabel_2);

		txtNombre = new JTextField();
		txtNombre.setBounds(36, 175, 216, 30);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);

		JLabel lblApellidos = new JLabel("Apellidos");
		lblApellidos.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblApellidos.setBounds(36, 218, 69, 14);
		contentPane.add(lblApellidos);

		txtApellidos = new JTextField();
		txtApellidos.setColumns(10);
		txtApellidos.setBounds(36, 246, 216, 30);
		contentPane.add(txtApellidos);

		JLabel lblNewLabel_3 = new JLabel("C\u00E9dula");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_3.setBounds(286, 149, 94, 14);
		contentPane.add(lblNewLabel_3);

		txtCedula = new JTextField();
		txtCedula.setBounds(286, 175, 226, 30);
		contentPane.add(txtCedula);
		txtCedula.setColumns(10);

		JLabel lblNewLabel_4 = new JLabel("Fecha de Nacimiento");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_4.setBounds(286, 219, 184, 14);
		contentPane.add(lblNewLabel_4);

		JSpinner spnNacimiento = new JSpinner();
		spnNacimiento.setModel(new SpinnerDateModel(new Date(1795492800000L), null, null, Calendar.DAY_OF_MONTH));
		spnNacimiento.setBounds(286, 246, 226, 30);
		contentPane.add(spnNacimiento);
		JSpinner.DateEditor editor = new JSpinner.DateEditor(spnNacimiento, "dd/MM/yyyy");
		spnNacimiento.setEditor(editor);

		JLabel lblNewLabel_5 = new JLabel("Correo Electr\u00F3nico");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_5.setBounds(36, 289, 175, 14);
		contentPane.add(lblNewLabel_5);

		txtCorreo = new JTextField();
		txtCorreo.setBounds(36, 315, 476, 30);
		contentPane.add(txtCorreo);
		txtCorreo.setColumns(10);

		cbxZona = new JComboBox();
		String[] zonasAsignadas = {"La Vega", "Santiago", "El Seibo", "Puerto Plata", "Santo Domingo", "Monte Cristi", "Samaná", "La Altagracia", "Azua", "San Juan", "Pedernales"};

		cbxCargo = new JComboBox();
		String[] cargos = {"Gerente", "Supervisor", "Analista", "Asistente", "Recursos Humanos"};

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(Color.RED);
		btnCancelar.setForeground(SystemColor.text);
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int opcion = JOptionPane.showConfirmDialog(
						null,
						"¿Está seguro de que desea cancelar el registro?",
						"Confirmar cancelación",
						JOptionPane.YES_NO_OPTION,
						JOptionPane.WARNING_MESSAGE
						);

				if (opcion == JOptionPane.YES_OPTION) {
					dispose();
				}
			}
		});
		btnCancelar.setBounds(443, 543, 110, 30);
		contentPane.add(btnCancelar);

		JButton btnRegistrar = new JButton("Registrar");
		btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnRegistrar.setForeground(SystemColor.text);
		btnRegistrar.setBackground(SystemColor.textHighlight);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String nombre = txtNombre.getText().trim();
				String apellidos = txtApellidos.getText().trim();
				String cedula = txtCedula.getText().trim().replace(" ","");
				String correo = txtCorreo.getText().trim();
				Date fechaNac = (Date) spnNacimiento.getValue();
				
				if(Movistar.getInstance().existeCedula(cedula)){
					JOptionPane.showMessageDialog(null,
							"La c\u00e9dula ya esta registrada. Intenta con otra",
							"C\u00e9dula Existente",
							JOptionPane.WARNING_MESSAGE);
					return;
				}

				if (nombre.isEmpty() || apellidos.isEmpty() || cedula.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Debe completar todos los campos", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
					return;
				}

				if (!rdtbnComercial.isSelected() && !rdbtnAdm.isSelected()) {
					JOptionPane.showMessageDialog(null, "Debe seleccionar un tipo de trabajador", "Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				Personal nuevoPersonal = null;
				int id = Movistar.getInstance().getLosEmpleados().size() + 1;

				if (rdtbnComercial.isSelected()) {
				    String zona = cbxZona.getSelectedItem().toString();
				    String tipo = rdtbnComercial.getText();
				    nuevoPersonal = new Comercial(id, nombre, apellidos, cedula, fechaNac, correo, "", 0.0, true, null, null, zona, 0.0, zona, 0.0, tipo);
				    Movistar.getInstance().registrarPersonal(nuevoPersonal);
				    Movistar.getInstance().guardarDatos();

				} else if (rdbtnAdm.isSelected()) {
				    String tipo = rdbtnAdm.getText();
				    String departamento = txtDepartamento.getText().trim();
				    String cargo = cbxCargo.getSelectedItem().toString();

				    if (departamento.isEmpty()) {
				        JOptionPane.showMessageDialog(null, "Debe ingresar el departamento", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
				        return;
				    }
				    nuevoPersonal = new Administrativo(id, nombre, apellidos, cedula, fechaNac, correo, "", 0.0, true,null, null, "Oficina Central", departamento, cargo, "Administrativo");
				    Movistar.getInstance().registrarPersonal(nuevoPersonal);
				    Movistar.getInstance().guardarDatos();
				}

				JOptionPane.showMessageDialog(null, "Personal registrado exitosamente.\n\nCree su Usuario en \"Activar\"\n\n", "Registro completado", JOptionPane.INFORMATION_MESSAGE);
				dispose();
			}
			
		});
		btnRegistrar.setBounds(315, 543, 116, 30);
		contentPane.add(btnRegistrar);
		
		JPanel panelTitulo = new JPanel();
		panelTitulo.setBackground(SystemColor.textHighlight);
		panelTitulo.setBounds(0, 0, 561, 82);
		contentPane.add(panelTitulo);
		panelTitulo.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("S\u00E9 uno de nuestros profesionales!");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setBounds(23, 13, 306, 56);
		panelTitulo.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
					
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(480, 17, 69, 53);
		panelTitulo.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon(RegistroDePersonal.class.getResource("/images/movistar_Blanco.png")));
								
		JLabel lblNewLabel_6 = new JLabel("Datos Personales:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_6.setBounds(24, 98, 148, 37);
		contentPane.add(lblNewLabel_6);
								
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel.setBackground(SystemColor.inactiveCaptionBorder);
		panel.setBounds(12, 373, 541, 140);
		contentPane.add(panel);
		panel.setLayout(null);
														
		JLabel lblTipoDeTrabajador = new JLabel("Tipo de Trabajador");
		lblTipoDeTrabajador.setBounds(12, 13, 165, 20);
		panel.add(lblTipoDeTrabajador);
		lblTipoDeTrabajador.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
										
		rdtbnComercial = new JRadioButton("Comercial");
		rdtbnComercial.setBounds(12, 42, 109, 23);
		panel.add(rdtbnComercial);
		rdtbnComercial.setBackground(SystemColor.inactiveCaptionBorder);
		rdtbnComercial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cbxZona.setEnabled(true);
				txtDepartamento.setEnabled(false);
				cbxCargo.setEnabled(false);
			}
		});
		rdtbnComercial.setFont(new Font("Tahoma", Font.BOLD, 11));
		buttonGroup.add(rdtbnComercial);
												
		rdbtnAdm = new JRadioButton("Administrativo");
		rdbtnAdm.setBackground(SystemColor.inactiveCaptionBorder);
		rdbtnAdm.setBounds(126, 42, 130, 23);
		panel.add(rdbtnAdm);
		rdbtnAdm.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				txtDepartamento.setEnabled(true);
				cbxCargo.setEnabled(true);
				cbxZona.setEnabled(false);
			}
		});
		rdbtnAdm.setFont(new Font("Tahoma", Font.BOLD, 11));
		buttonGroup.add(rdbtnAdm);
														
		JLabel lblNewLabel_9 = new JLabel("Zona Asignada");
		lblNewLabel_9.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_9.setBounds(12, 74, 148, 14);
		panel.add(lblNewLabel_9);
		cbxZona_1 = new JComboBox<String>();
		cbxZona_1.setBounds(12, 101, 158, 20);
		panel.add(cbxZona_1);
		cbxZona_1.setModel(new DefaultComboBoxModel<String>(zonasAsignadas));
		cbxZona_1.setEnabled(false);
															
		JLabel lblNewLabel_10 = new JLabel("Departamento");
		lblNewLabel_10.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_10.setBounds(180, 74, 109, 14);
		panel.add(lblNewLabel_10);
																		
		txtDepartamento = new JTextField();
		txtDepartamento.setBounds(182, 101, 162, 20);
		panel.add(txtDepartamento);
		txtDepartamento.setEnabled(false);
		txtDepartamento.setColumns(10);
																				
		JLabel lblNewLabel_11 = new JLabel("Cargo");
		lblNewLabel_11.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_11.setBounds(356, 74, 46, 14);
		panel.add(lblNewLabel_11);
		cbxCargo_1 = new JComboBox<String>();
		cbxCargo_1.setBounds(356, 101, 173, 20);
		panel.add(cbxCargo_1);
		cbxCargo_1.setModel(new DefaultComboBoxModel<String>(cargos));
		cbxCargo_1.setEnabled(false);
		cbxZona = cbxZona_1;
		cbxCargo = cbxCargo_1;
	}
}
