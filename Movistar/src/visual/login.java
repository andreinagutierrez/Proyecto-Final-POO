package visual;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Movistar;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.TitledBorder;
import java.awt.SystemColor;
import java.awt.Color;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EtchedBorder;

public class login extends JFrame {

	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField passwordText;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				Movistar.getInstance();
				
				try {
					login frame = new login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public login() {
		setTitle("Iniciar Sesi\u00F3n");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 588, 395);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.inactiveCaptionBorder);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setBounds(314, 5, 148, 111);
		lblNewLabel_4.setIcon(new ImageIcon(login.class.getResource("/images/logomovistarmini.png")));
		
		JPanel panel = new JPanel();
		panel.setBounds(5, 5, 227, 351);
		panel.setBackground(new Color(0, 102, 255));
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(12, 36, 64, 64);
		lblNewLabel.setIcon(new ImageIcon(login.class.getResource("/images/user_64_blanco.png")));
		
		JLabel lblNewLabel_3 = new JLabel("Inicia Sesi\u00F3n");
		lblNewLabel_3.setBounds(87, 56, 97, 21);
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Lucida Grande", Font.BOLD, 16));
		
		JLabel lblNewLabel_1 = new JLabel("Usuario:");
		lblNewLabel_1.setBounds(12, 129, 88, 16);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		
		txtUsuario = new JTextField();
		txtUsuario.setBounds(12, 151, 182, 28);
		txtUsuario.setBackground(SystemColor.window);
		txtUsuario.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Contrase\u00F1a:");
		lblNewLabel_2.setBounds(12, 192, 109, 16);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		
		passwordText = new JPasswordField();
		passwordText.setBounds(12, 221, 182, 29);
		passwordText.setBackground(SystemColor.window);
		
		JButton btnLogin = new JButton("Acceder");
		btnLogin.setBounds(12, 291, 182, 35);
		btnLogin.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 13));
		btnLogin.setBackground(new Color(0, 191, 255));
		btnLogin.setForeground(SystemColor.text);
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String user = txtUsuario.getText();
				String clave = new String(passwordText.getPassword());
				
				if(Movistar.getInstance().confirmarSesion(user, clave)) {
					Principal frame = new Principal();
					dispose();
					frame.setVisible(true);
				} else {
					 JOptionPane.showMessageDialog(login.this, "Usuario o contrase\u00F1a incorrectos",
			                    "Error", JOptionPane.ERROR_MESSAGE);
			            passwordText.setText("");
				}
			}
		});
		
		JLabel lblNewLabel_5 = new JLabel("\u00A1Bienvenido al Portal Movistar!");
		lblNewLabel_5.setBounds(291, 129, 229, 17);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_5.setForeground(new Color(0, 102, 255));
		
		JLabel lblNewLabel_6 = new JLabel("Activa tu Cuenta");
		lblNewLabel_6.setBounds(347, 315, 115, 17);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JButton btnNewButton = new JButton("Activar");
		btnNewButton.setBounds(467, 310, 91, 25);
		btnNewButton.setBackground(SystemColor.textHighlight);
		btnNewButton.setForeground(Color.WHITE);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ActivarCuenta mostrar = new ActivarCuenta();
				mostrar.setLocationRelativeTo(null);
				mostrar.setVisible(true);
				
			}
		});
		contentPane.setLayout(null);
		contentPane.add(panel);
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_3);
		panel.add(lblNewLabel_1);
		panel.add(lblNewLabel_2);
		panel.add(txtUsuario);
		panel.add(passwordText);
		panel.add(btnLogin);
		contentPane.add(lblNewLabel_4);
		contentPane.add(lblNewLabel_5);
		contentPane.add(lblNewLabel_6);
		contentPane.add(btnNewButton);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_1.setBackground(SystemColor.inactiveCaptionBorder);
		panel_1.setBounds(244, 167, 96, 63);
		contentPane.add(panel_1);
		
		JLabel lblNewLabel_7 = new JLabel("Planes");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblNewLabel_8 = new JLabel("a tu medida");
		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addGap(23)
							.addComponent(lblNewLabel_7, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addContainerGap()
							.addComponent(lblNewLabel_8, GroupLayout.PREFERRED_SIZE, 72, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addGap(11)
					.addComponent(lblNewLabel_7)
					.addGap(3)
					.addComponent(lblNewLabel_8)
					.addContainerGap())
		);
		panel_1.setLayout(gl_panel_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_2.setBackground(SystemColor.inactiveCaptionBorder);
		panel_2.setBounds(352, 167, 96, 63);
		contentPane.add(panel_2);
		
		JLabel lblFacturas = new JLabel("Facturas");
		lblFacturas.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblAlDa = new JLabel("al d\u00EDa");
		GroupLayout gl_panel_2 = new GroupLayout(panel_2);
		gl_panel_2.setHorizontalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_2.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_2.createSequentialGroup()
							.addGap(10)
							.addComponent(lblAlDa, GroupLayout.PREFERRED_SIZE, 51, GroupLayout.PREFERRED_SIZE))
						.addComponent(lblFacturas, GroupLayout.PREFERRED_SIZE, 72, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		gl_panel_2.setVerticalGroup(
			gl_panel_2.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_2.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblFacturas)
					.addGap(1)
					.addComponent(lblAlDa, GroupLayout.DEFAULT_SIZE, 16, Short.MAX_VALUE)
					.addContainerGap())
		);
		panel_2.setLayout(gl_panel_2);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel_3.setBackground(SystemColor.inactiveCaptionBorder);
		panel_3.setBounds(462, 167, 96, 63);
		contentPane.add(panel_3);
		
		JLabel lblSoporte = new JLabel("Soporte");
		lblSoporte.setFont(new Font("Tahoma", Font.BOLD, 13));
		
		JLabel lblSiempre = new JLabel("siempre");
		GroupLayout gl_panel_3 = new GroupLayout(panel_3);
		gl_panel_3.setHorizontalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_3.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(lblSoporte, GroupLayout.PREFERRED_SIZE, 56, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(24, Short.MAX_VALUE))
						.addGroup(gl_panel_3.createSequentialGroup()
							.addComponent(lblSiempre, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addGap(22))))
		);
		gl_panel_3.setVerticalGroup(
			gl_panel_3.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_3.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblSoporte)
					.addGap(1)
					.addComponent(lblSiempre)
					.addContainerGap())
		);
		panel_3.setLayout(gl_panel_3);
	}
}
