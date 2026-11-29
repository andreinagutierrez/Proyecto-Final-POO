package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import logico.Cliente;
import logico.Movistar;
import javax.swing.LayoutStyle.ComponentPlacement;

public class RegistroCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textNombre;
	private JTextField textApellidos;
	private JTextField textCedula;
	private JTextField textTelefono;
	private JTextField textUser;
	private JPasswordField passwordField;


	public RegistroCliente() {
		setTitle("Registrar Cliente");
		setModal(true);
		setBounds(100, 100, 380, 420);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JLabel lblNewLabel = new JLabel("Nombre");

		JLabel lblApellidos = new JLabel("Apellidos");

		textNombre = new JTextField();
		textNombre.setColumns(10);

		textApellidos = new JTextField();
		textApellidos.setColumns(10);

		JLabel lblCdula = new JLabel("C\u00E9dula");

		textCedula = new JTextField();
		textCedula.setColumns(10);

		JLabel lblTelefono = new JLabel("Telefono");

		textTelefono = new JTextField();
		textTelefono.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Genera tu usuario");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 14));

		JLabel lblUsuario = new JLabel("Usuario");

		textUser = new JTextField();
		textUser.setColumns(10);

		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		lblNewLabel_2.setIcon(new ImageIcon(RegistroCliente.class.getResource("/images/logomini.png")));

		JLabel lblNewLabel_3 = new JLabel("Unete a Movistar!");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 14));

		JLabel lblClave = new JLabel("Clave");

		passwordField = new JPasswordField();
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(6)
							.addComponent(lblApellidos, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
							.addGap(68)
							.addComponent(lblTelefono, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(6)
							.addComponent(textApellidos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(textTelefono, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
									.addGroup(gl_contentPanel.createSequentialGroup()
										.addGap(6)
										.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
										.addGap(18))
									.addGroup(gl_contentPanel.createSequentialGroup()
										.addContainerGap(6, Short.MAX_VALUE)
										.addComponent(lblNewLabel_2)
										.addGap(27)))
								.addGroup(gl_contentPanel.createSequentialGroup()
									.addContainerGap()
									.addComponent(lblNewLabel)
									.addPreferredGap(ComponentPlacement.RELATED)))
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addComponent(lblCdula, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
								.addComponent(textCedula, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblNewLabel_3)))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addContainerGap()
							.addComponent(textUser, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addComponent(lblClave, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
								.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE))))
					.addGap(137))
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblUsuario, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(284, Short.MAX_VALUE))
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel_1)
					.addContainerGap(254, Short.MAX_VALUE))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(19)
							.addComponent(lblNewLabel_3)
							.addGap(34)
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblCdula)
								.addComponent(lblNewLabel)))
						.addComponent(lblNewLabel_2))
					.addGap(6)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(textNombre, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textCedula, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(24)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(lblApellidos)
						.addComponent(lblTelefono))
					.addGap(6)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
						.addComponent(textApellidos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textTelefono, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(39)
					.addComponent(lblNewLabel_1)
					.addGap(18)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblUsuario)
						.addComponent(lblClave))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textUser, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(31))
		);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Registrar");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						guardarCliente();
					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cancelar");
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

	private int generarSiguienteId() {
		int maxId = 0;
		for (Cliente c : Movistar.getInstance().getLosClientes()) {
			if (c.getId() > maxId) {
				maxId = c.getId();
			}
		}
		return maxId + 1;
	}

	private void guardarCliente() {
		String nombre = textNombre.getText();
		String apellidos = textApellidos.getText();
		String cedula = textCedula.getText();
		String telefono = textTelefono.getText();
		String usuario = textUser.getText();
		String clave = new String(passwordField.getPassword());
		
		if(Movistar.getInstance().existeUsuario(usuario, null, null)){
			JOptionPane.showMessageDialog(this,
					"El usuario ya existe. Intenta con otro",
					"Usuario Existente",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (nombre.isEmpty() || apellidos.isEmpty() || cedula.isEmpty() || telefono.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"Complete todos los campos.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		int id = generarSiguienteId();
		Cliente nuevoCliente = new Cliente(id, nombre, apellidos, cedula, telefono, 0.0, usuario, clave);

		boolean registrado = Movistar.getInstance().registrarCliente(nuevoCliente);
		if (!registrado) {
			JOptionPane.showMessageDialog(this, "No se pudo registrar el cliente.", "Registro fallido", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Movistar.getInstance().guardarDatos();
		JOptionPane.showMessageDialog(this, "Cliente registrado con éxito.", "Registro completado", JOptionPane.INFORMATION_MESSAGE);
		dispose();
	}
}