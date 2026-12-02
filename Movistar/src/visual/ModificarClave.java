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
		setBounds(100, 100, 324, 314);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblNewLabel_1 = new JLabel("Cambio de Contrase\u00F1a");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 15));
		
		JLabel lblNewLabel_2 = new JLabel("Contrase\u00F1a Actual:");
		
		passwordFieldActcual = new JPasswordField();
		
		JLabel lblNuevaContrasea = new JLabel("Nueva Contrase\u00F1a:");
		
		passwordFieldNueva = new JPasswordField();
		
		JLabel lblValidar = new JLabel("Validar:");
		
		passwordFieldValidar = new JPasswordField();
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING, false)
							.addComponent(lblNewLabel)
							.addComponent(lblNewLabel_1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(lblNewLabel_2)
							.addComponent(passwordFieldActcual))
						.addComponent(lblNuevaContrasea, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE)
						.addComponent(passwordFieldNueva, GroupLayout.PREFERRED_SIZE, 178, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblValidar, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE)
						.addComponent(passwordFieldValidar, GroupLayout.PREFERRED_SIZE, 178, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(256, Short.MAX_VALUE))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel_1)
						.addComponent(lblNewLabel))
					.addGap(18)
					.addComponent(lblNewLabel_2)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(passwordFieldActcual, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(lblNuevaContrasea)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(passwordFieldNueva, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(lblValidar)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(passwordFieldValidar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(8, Short.MAX_VALUE))
		);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Guardar Cambio");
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
