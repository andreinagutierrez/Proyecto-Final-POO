package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Cliente;
import logico.Movistar;
import logico.Personal;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;

public class ActivarCuenta extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textCedula;
	private JTextField textUsuario;
	private JPasswordField passwordField;

	/**
	 * Create the dialog.
	 */
	public ActivarCuenta() {
		setTitle("Activaci\u00F3n de Cuenta");
		setBounds(100, 100, 452, 385);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(5, 5, 423, 56);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblNewLabel_2 = new JLabel("Ingresa tu C\u00e9dula:");
		lblNewLabel_2.setBounds(15, 79, 128, 19);
		lblNewLabel_2.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.inactiveCaptionBorder);
		panel_1.setBounds(15, 212, 399, 73);
		panel_1.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblCreaTuUsuario = new JLabel("Crea tu Usuario:");
		lblCreaTuUsuario.setBounds(13, 182, 130, 17);
		lblCreaTuUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblUsuario = new JLabel("Usuario:");
		lblUsuario.setBackground(SystemColor.inactiveCaptionBorder);
		lblUsuario.setBounds(14, 15, 130, 17);
		lblUsuario.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblContrasea = new JLabel("Contrase\u00F1a:");
		lblContrasea.setBounds(195, 15, 130, 17);
		lblContrasea.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		textUsuario = new JTextField();
		textUsuario.setBounds(14, 45, 169, 22);
		textUsuario.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(195, 45, 192, 22);
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(14, 0, 70, 52);
		lblNewLabel.setIcon(new ImageIcon(ActivarCuenta.class.getResource("/images/movistar_Blanco.png")));
		
		JLabel lblNewLabel_1 = new JLabel("\u00a1Bienvenido a Movistar!");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setBounds(94, 9, 194, 43);
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 15));
		contentPanel.add(panel);
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		contentPanel.add(lblNewLabel_2);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		panel_1.add(textUsuario);
		panel_1.add(lblUsuario);
		panel_1.add(passwordField);
		panel_1.add(lblContrasea);
		contentPanel.add(lblCreaTuUsuario);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.inactiveCaptionBorder);
		panel_2.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_2.setBounds(15, 111, 401, 47);
		contentPanel.add(panel_2);
		panel_2.setLayout(null);
		
		textCedula = new JTextField();
		textCedula.setBounds(12, 13, 377, 22);
		panel_2.add(textCedula);
		textCedula.setColumns(10);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Activar");
				okButton.setBackground(SystemColor.textHighlight);
				okButton.setForeground(SystemColor.text);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						activarCuenta();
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
				cancelButton.setForeground(Color.WHITE);
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int opcion = JOptionPane.showConfirmDialog(null, "\u00bfDesea cancelar el registro?", "Aviso",JOptionPane.YES_NO_OPTION);
						if(opcion == JOptionPane.YES_OPTION) {
							dispose();
						}
						
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	public void activarCuenta() {
		String cedula = textCedula.getText().trim().replace(" ", "");
		String usuario = textUsuario.getText();
		String clave = new String(passwordField.getPassword());

		if (cedula.trim().isEmpty() || usuario.trim().isEmpty() || clave.trim().isEmpty()) {
		    JOptionPane.showMessageDialog(this, "Debe llenar todos los campos.");
		    return;
		}
		if(Movistar.getInstance().existeUsuario(usuario, null, null)) {
			JOptionPane.showMessageDialog(this, "El usuario ingresado ya existe.");
		    return;
		}

		for(Cliente c: Movistar.getInstance().getLosClientes()) {
			if(c.getCedula().equalsIgnoreCase(cedula) && !c.isCuentaActiva() && c.getUsuario() == null) {
				c.setUsuario(usuario);
				c.setClave(clave);
				c.setCuentaActiva(true);
				Movistar.getInstance().guardarDatos();
				JOptionPane.showMessageDialog(this, "¡Bienvenido a Movistar!\n\nCuenta activada con \u00e9xito!");
				dispose();
				return;
			}
		}
		for(Personal c: Movistar.getInstance().getLosEmpleados()) {
			if(c.getCedula().equalsIgnoreCase(cedula) && !c.isCuentaActiva() && c.getUsuario() == null) {
				c.setUsuario(usuario);
				c.setClave(clave);
				c.setCuentaActiva(true);
				Movistar.getInstance().guardarDatos();
				JOptionPane.showMessageDialog(this, "¡Bienvenido a Movistar!\n\nCuenta activada con \u00e9xito!");
				dispose();
				return;
			}
		}
		JOptionPane.showMessageDialog(this, "La c\u00e9dula no esta registrada o ya fue activada.");
		
	}
}
