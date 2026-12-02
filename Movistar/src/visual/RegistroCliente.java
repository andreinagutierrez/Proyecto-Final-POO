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
import java.awt.SystemColor;
import java.awt.Color;

public class RegistroCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textNombre;
	private JTextField textApellidos;
	private JTextField textCedula;
	private JTextField textTelefono;


	public RegistroCliente() {
		setTitle("Registrar Cliente");
		setModal(true);
		setBounds(100, 100, 584, 397);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel.setBounds(12, 140, 72, 22);

		JLabel lblApellidos = new JLabel("Apellidos");
		lblApellidos.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblApellidos.setBounds(12, 218, 80, 16);

		textNombre = new JTextField();
		textNombre.setBounds(12, 175, 258, 29);
		textNombre.setColumns(10);

		textApellidos = new JTextField();
		textApellidos.setBounds(12, 244, 258, 29);
		textApellidos.setColumns(10);

		JLabel lblCdula = new JLabel("C\u00E9dula");
		lblCdula.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCdula.setBounds(286, 143, 80, 16);

		textCedula = new JTextField();
		textCedula.setBounds(284, 175, 269, 29);
		textCedula.setColumns(10);

		JLabel lblTelefono = new JLabel("Tel\u00e9fono");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTelefono.setBounds(286, 218, 80, 16);

		textTelefono = new JTextField();
		textTelefono.setBounds(286, 244, 267, 29);
		textTelefono.setColumns(10);
		contentPanel.setLayout(null);
		contentPanel.add(lblApellidos);
		contentPanel.add(textApellidos);
		contentPanel.add(textNombre);
		contentPanel.add(lblNewLabel);
		contentPanel.add(lblCdula);
		contentPanel.add(textCedula);
		contentPanel.add(lblTelefono);
		contentPanel.add(textTelefono);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 0, 565, 87);
		contentPanel.add(panel);
		panel.setLayout(null);
		
				JLabel lblNewLabel_2 = new JLabel("");
				lblNewLabel_2.setBounds(473, 22, 64, 52);
				panel.add(lblNewLabel_2);
				lblNewLabel_2.setFont(new Font("Lucida Grande", Font.BOLD, 13));
				lblNewLabel_2.setIcon(new ImageIcon(RegistroCliente.class.getResource("/images/movistar_Blanco.png")));
				
						JLabel lblNewLabel_3 = new JLabel("\u00a1Unete a Movistar!");
						lblNewLabel_3.setForeground(SystemColor.text);
						lblNewLabel_3.setBounds(12, 22, 198, 52);
						panel.add(lblNewLabel_3);
						lblNewLabel_3.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
						
						JLabel lblNewLabel_1 = new JLabel("Datos Personales:");
						lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
						lblNewLabel_1.setBounds(10, 111, 135, 16);
						contentPanel.add(lblNewLabel_1);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Registrar");
				okButton.setForeground(SystemColor.text);
				okButton.setBackground(SystemColor.textHighlight);
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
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
				cancelButton.setBackground(Color.RED);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.setForeground(SystemColor.text);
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
		String cedula = textCedula.getText().trim().replace(" ", "");
		String telefono = textTelefono.getText();
		
		if(Movistar.getInstance().existeCedula(cedula)){
			JOptionPane.showMessageDialog(this,
					"La c\u00e9dula ya esta registrada. Intenta con otra",
					"C\u00e9dula Existente",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (nombre.isEmpty() || apellidos.isEmpty() || cedula.isEmpty() || telefono.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"Complete todos los campos.",
					"Campos incompletos",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		int id = generarSiguienteId();
		Cliente nuevoCliente = new Cliente(id, nombre, apellidos, cedula, telefono, 0.0, null, null);

		boolean registrado = Movistar.getInstance().registrarCliente(nuevoCliente);
		if (!registrado) {
			JOptionPane.showMessageDialog(this, "No se pudo registrar el cliente.", "Registro fallido", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Movistar.getInstance().guardarDatos();
		JOptionPane.showMessageDialog(this, "Cliente registrado con \u00c9xito.\n\n" + "Cree su Usuario en \"Activar\"\n\n", "Registro completado", JOptionPane.INFORMATION_MESSAGE);
		dispose();
	}
}