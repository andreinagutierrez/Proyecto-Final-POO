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

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class ModificarClave extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JPasswordField passwordFieldActcual;
	private JPasswordField passwordFieldNueva;
	private JPasswordField passwordFieldValidar;


	/**
	 * Create the dialog.
	 */
	public ModificarClave() {
		setTitle("Cambio de Contrase\u00F1a");
		setBounds(100, 100, 326, 372);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(17, 18, 0, 0);
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblNewLabel_1 = new JLabel("Cambio de Contrase\u00F1a");
		lblNewLabel_1.setForeground(SystemColor.textHighlightText);
		lblNewLabel_1.setBounds(17, 13, 189, 25);
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 17));
		
		JLabel lblNewLabel_2 = new JLabel("Contrase\u00F1a Actual:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setBounds(17, 56, 175, 16);
		
		passwordFieldActcual = new JPasswordField();
		passwordFieldActcual.setBounds(17, 79, 263, 27);
		
		JLabel lblNuevaContrasea = new JLabel("Nueva Contrase\u00F1a:");
		lblNuevaContrasea.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNuevaContrasea.setForeground(SystemColor.desktop);
		lblNuevaContrasea.setBounds(17, 119, 175, 16);
		
		passwordFieldNueva = new JPasswordField();
		passwordFieldNueva.setBounds(17, 148, 263, 31);
		
		JLabel lblValidar = new JLabel("Validar:");
		lblValidar.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblValidar.setBounds(17, 192, 119, 16);
		
		passwordFieldValidar = new JPasswordField();
		passwordFieldValidar.setBounds(17, 220, 263, 30);
		contentPanel.setLayout(null);
		contentPanel.add(lblNewLabel);
		contentPanel.add(lblNewLabel_1);
		contentPanel.add(lblNewLabel_2);
		contentPanel.add(passwordFieldActcual);
		contentPanel.add(lblNuevaContrasea);
		contentPanel.add(passwordFieldNueva);
		contentPanel.add(lblValidar);
		contentPanel.add(passwordFieldValidar);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 0, 308, 45);
		contentPanel.add(panel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Guardar Cambios");
				okButton.setBackground(SystemColor.textHighlight);
				okButton.setForeground(SystemColor.text);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						guardarCambio();
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
		}
	}
	private void guardarCambio() {
		
		String actual = new String(passwordFieldActcual.getPassword()).trim();
		String nueva = new String(passwordFieldNueva.getPassword()).trim();
		String validar = new String(passwordFieldValidar.getPassword()).trim();
		Cliente cli = Movistar.getClienteActual();
		Personal emp = Movistar.getUsuarioActual();
		if(emp != null && !emp.getClave().equals(actual)) {
			JOptionPane.showMessageDialog(null, "La contrase\u00f1a actual no coincide", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if(cli != null && !cli.getClave().equals(actual)) {
			JOptionPane.showMessageDialog(null, "La contrase\u00f1a actual no coincide", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if(actual.isEmpty() || nueva.isEmpty() || validar.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Debe completar todos los campos", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if(!nueva.equals(validar)) {
			JOptionPane.showMessageDialog(null, "Las contrase\u00f1as no coinciden", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (emp != null) {
		    emp.setClave(nueva);
		} else if (cli != null) {
		    cli.setClave(nueva);
		}
		Movistar.getInstance().guardarDatos();
		JOptionPane.showMessageDialog(null, "Cambio Realizado", "Cambio Realizado", JOptionPane.WARNING_MESSAGE);
		this.dispose();
	}
}
