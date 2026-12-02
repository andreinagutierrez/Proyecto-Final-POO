package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Administrativo;
import logico.Cliente;
import logico.Comercial;
import logico.Movistar;
import logico.Personal;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.border.TitledBorder;

public class SesionActual extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textNombre;
	private JTextField textRol;
	private JTextField textUser;
	private JPasswordField passwordField;
	private boolean vista = false;


	/**
	 * Create the dialog.
	 */
	public SesionActual() {
		setTitle("Sesi\u00f3n Actual");
		setBounds(100, 100, 390, 339);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.WEST);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(SesionActual.class.getResource("/images/user_64.png")));
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		JLabel lblUsuario = new JLabel("Usuario:");
		lblUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		JLabel lblRol = new JLabel("Rol:");
		lblRol.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		textNombre = new JTextField();
		textNombre.setEditable(false);
		textNombre.setColumns(10);
		
		textRol = new JTextField();
		textRol.setEditable(false);
		textRol.setColumns(10);
		
		textUser = new JTextField();
		textUser.setEditable(false);
		textUser.setColumns(10);
		
		JLabel lblContrasea = new JLabel("Contrase\u00F1a:");
		lblContrasea.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		passwordField = new JPasswordField();
		passwordField.setEditable(false);
		if(Movistar.getUsuarioActual() != null) {
			passwordField.setText(Movistar.getUsuarioActual().getClave());
		}else if(Movistar.getClienteActual() != null) {
			passwordField.setText(Movistar.getClienteActual().getClave());
			
		}
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Ver");
		chckbxNewCheckBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(vista) {
					vista = !vista;
					passwordField.setEchoChar('*');
				}else if(!vista) {
					vista = !vista;
					passwordField.setEchoChar((char)0);
				}
			}
		});
		
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(153)
							.addComponent(lblNewLabel))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addComponent(lblNewLabel_1)
								.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblUsuario, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
								.addComponent(textUser, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addGap(36)
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING, false)
								.addComponent(passwordField)
								.addComponent(textRol)
								.addComponent(lblRol, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblContrasea, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(chckbxNewCheckBox)))
					.addContainerGap(141, Short.MAX_VALUE))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel)
					.addGap(18)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_1)
						.addComponent(lblRol, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textRol, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(40)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblUsuario, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblContrasea, GroupLayout.PREFERRED_SIZE, 19, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textUser, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(chckbxNewCheckBox))
					.addContainerGap(32, Short.MAX_VALUE))
		);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Cambiar Contrase\u00F1a");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						ModificarClave mostrar = new ModificarClave();
						mostrar.setModal(true);
						mostrar.setLocationRelativeTo(null);
						mostrar.setVisible(true);
						if (Movistar.getUsuarioActual() != null) {
							passwordField.setText(Movistar.getUsuarioActual().getClave());
						} else if (Movistar.getClienteActual() != null) {
							passwordField.setText(Movistar.getClienteActual().getClave());
						}
						
						
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar Sesi\u00f3n");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						Movistar.setClienteActual(null);
						Movistar.setUsuarioActual(null);
						dispose();
						cerrarVentanasYAbrirLogin();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
		cargarDataSesion();
	}
	private void cargarDataSesion() {
		Personal emp = Movistar.getUsuarioActual();
		Cliente cli = Movistar.getClienteActual();
		if(emp != null) {
			textNombre.setText(emp.getNombre() + " " + emp.getApellidos());
			textUser.setText(emp.getUsuario());
			if(emp instanceof Administrativo) {
				textRol.setText("Administrativo");
			}else if(emp instanceof Comercial) {
				textRol.setText("Comercial");
			}
		}else if(cli != null) {
			textNombre.setText(cli.getNombre() + " " + cli.getApeliidos());
			textUser.setText(cli.getUsuario());
			textRol.setText("Cliente Movistar");
		}
	}
	private void cerrarVentanasYAbrirLogin() {
		Movistar.getInstance().guardarDatos();
		for (java.awt.Window w : java.awt.Window.getWindows()) {
			w.dispose();
		}
		login ventanaLogin = new login();
		ventanaLogin.setVisible(true);
	}
}
