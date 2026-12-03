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
import java.awt.SystemColor;
import java.awt.Color;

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
		setBounds(100, 100, 441, 490);
		getContentPane().setLayout(null);
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBounds(0, 0, 423, 407);
		contentPanel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(contentPanel);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(172, 86, 64, 64);
		lblNewLabel.setIcon(new ImageIcon(SesionActual.class.getResource("/images/user_64.png")));
		contentPanel.setLayout(null);
		contentPanel.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 0, 423, 58);
		contentPanel.add(panel);
		panel.setLayout(null);
		
		JLabel label = new JLabel("");
		label.setIcon(new ImageIcon(SesionActual.class.getResource("/images/movistar_Blanco.png")));
		label.setFont(new Font("Tahoma", Font.BOLD, 13));
		label.setBounds(344, 0, 67, 58);
		panel.add(label);
		
		JLabel lblNewLabel_2 = new JLabel("Sesi\u00F3n Actual");
		lblNewLabel_2.setForeground(SystemColor.text);
		lblNewLabel_2.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblNewLabel_2.setBounds(12, 13, 142, 32);
		panel.add(lblNewLabel_2);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.window);
		panel_1.setBounds(28, 202, 372, 167);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setBounds(12, 13, 60, 20);
		panel_1.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		textNombre = new JTextField();
		textNombre.setBounds(12, 40, 141, 22);
		panel_1.add(textNombre);
		textNombre.setEditable(false);
		textNombre.setColumns(10);
		
		textRol = new JTextField();
		textRol.setBounds(185, 40, 116, 22);
		panel_1.add(textRol);
		textRol.setEditable(false);
		textRol.setColumns(10);
		JLabel lblRol = new JLabel("Rol:");
		lblRol.setBounds(185, 14, 67, 19);
		panel_1.add(lblRol);
		lblRol.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		JLabel lblContrasea = new JLabel("Contrase\u00F1a:");
		lblContrasea.setBounds(185, 77, 116, 19);
		panel_1.add(lblContrasea);
		lblContrasea.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Ver");
		chckbxNewCheckBox.setFont(new Font("Tahoma", Font.BOLD, 13));
		chckbxNewCheckBox.setBackground(SystemColor.window);
		chckbxNewCheckBox.setBounds(309, 102, 55, 25);
		panel_1.add(chckbxNewCheckBox);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(185, 103, 116, 22);
		panel_1.add(passwordField);
		passwordField.setEditable(false);
		JLabel lblUsuario = new JLabel("Usuario:");
		lblUsuario.setBounds(12, 77, 67, 19);
		panel_1.add(lblUsuario);
		lblUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		textUser = new JTextField();
		textUser.setBounds(14, 103, 139, 22);
		panel_1.add(textUser);
		textUser.setEditable(false);
		textUser.setColumns(10);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlight);
		panel_2.setBounds(28, 163, 372, 39);
		contentPanel.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("Datos de la Cuenta");
		lblNewLabel_3.setForeground(SystemColor.text);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_3.setBounds(12, 13, 171, 16);
		panel_2.add(lblNewLabel_3);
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
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBounds(0, 403, 423, 40);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane);
			{
				JButton okButton = new JButton("Cambiar Contrase\u00F1a");
				okButton.setBackground(SystemColor.textHighlight);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.setForeground(SystemColor.text);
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
				cancelButton.setForeground(Color.WHITE);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.setBackground(Color.RED);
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
	        passwordField.setText(emp.getClave());
	        if(emp instanceof Administrativo) {
	            textRol.setText("Administrativo");
	        }else if(emp instanceof Comercial) {
	            textRol.setText("Comercial");
	        }
	    }else if(cli != null) {
	        textNombre.setText(cli.getNombre() + " " + cli.getApeliidos());
	        textUser.setText(cli.getUsuario());
	        passwordField.setText(cli.getClave());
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
