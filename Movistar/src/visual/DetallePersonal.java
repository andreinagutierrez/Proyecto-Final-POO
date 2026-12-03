package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.border.TitledBorder;

import logico.Administrativo;
import logico.Comercial;
import logico.Movistar;
import logico.Personal;

import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DetallePersonal extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textCedula;
	private JTextField textCorreo;
	private JTextField textUsuario;
	private JTextField textTipo;
	private Personal logueado;

	/**
	 * Create the dialog.
	 */
	public DetallePersonal(Personal emp) {
		logueado = emp;
		setTitle("Detalle Personal");
		setBounds(100, 100, 317, 617);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		
		JPanel panel_2 = new JPanel();
		panel_2.setLayout(null);
		panel_2.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_2.setBackground(SystemColor.window);
		
		JLabel lblDatosEmpleado = new JLabel("Datos Empleado");
		lblDatosEmpleado.setForeground(SystemColor.menu);
		lblDatosEmpleado.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		lblDatosEmpleado.setBounds(14, 0, 94, 34);
		panel_2.add(lblDatosEmpleado);
		
		JLabel label_1 = new JLabel("Nombre");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_1.setBounds(14, 52, 85, 16);
		panel_2.add(label_1);
		
		JLabel label_2 = new JLabel("Apellido");
		label_2.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_2.setBounds(152, 52, 85, 16);
		panel_2.add(label_2);
		
		textNombre = new JTextField();
		textNombre.setColumns(10);
		textNombre.setText(logueado.getNombre());
		textNombre.setBounds(14, 75, 116, 25);
		panel_2.add(textNombre);
		
		textApellido = new JTextField();
		textApellido.setColumns(10);
		textApellido.setText(logueado.getApellidos());
		textApellido.setBounds(152, 75, 123, 25);
		panel_2.add(textApellido);
		
		textCedula = new JTextField();
		textCedula.setEditable(false);
		textCedula.setColumns(10);
		textCedula.setText(logueado.getCedula());
		textCedula.setBounds(14, 154, 116, 22);
		panel_2.add(textCedula);
		
		JLabel label_3 = new JLabel("C\u00E9dula");
		label_3.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_3.setBounds(14, 131, 85, 16);
		panel_2.add(label_3);
		
		JLabel lblCorreo = new JLabel("Correo");
		lblCorreo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCorreo.setBounds(152, 131, 85, 16);
		panel_2.add(lblCorreo);
		
		textCorreo = new JTextField();
		textCorreo.setColumns(10);
		textCorreo.setText(logueado.getCorreo());
		textCorreo.setBounds(152, 154, 123, 22);
		panel_2.add(textCorreo);
		
		JLabel label_5 = new JLabel("Usuario");
		label_5.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_5.setBounds(14, 262, 85, 16);
		panel_2.add(label_5);
		
		textUsuario = new JTextField();
		textUsuario.setEditable(false);
		textUsuario.setColumns(10);
		textUsuario.setText(logueado.getUsuario());
		textUsuario.setBounds(14, 291, 188, 22);
		panel_2.add(textUsuario);
		
		JPanel panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setBackground(SystemColor.textHighlight);
		panel_3.setBounds(0, 0, 296, 39);
		panel_2.add(panel_3);
		
		JPanel panel_4 = new JPanel();
		panel_4.setLayout(null);
		panel_4.setBackground(SystemColor.textHighlight);
		panel_4.setBounds(0, 209, 296, 39);
		panel_2.add(panel_4);
		
		JLabel label_6 = new JLabel("Datos Usuario");
		label_6.setForeground(Color.WHITE);
		label_6.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		label_6.setBounds(12, 0, 98, 32);
		panel_4.add(label_6);
		
		JPanel panel_1 = new JPanel();
		
		JButton btnNewButton = new JButton("Desactivar");
		if(logueado instanceof Administrativo) {
			btnNewButton.setVisible(false);
		}
		if(!logueado.isEstado()) {
			btnNewButton.setText("Activar");
		}
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (logueado.isEstado()) {
					int opcion = JOptionPane.showConfirmDialog(
						DetallePersonal.this,
						"\u00bfSeguro que deseas desactivar a este trabajador?",
						"Confirmar desactivaci\u00f3n",
						JOptionPane.YES_NO_OPTION
					);

					if (opcion == JOptionPane.YES_OPTION) {
						logueado.setEstado(false);
						Movistar.getInstance().guardarDatos();
						JOptionPane.showMessageDialog(
							DetallePersonal.this,
							"Empleado desactivado.",
							"Listo",
							JOptionPane.INFORMATION_MESSAGE
						);
						dispose();
					}
				} else {
					int opcion = JOptionPane.showConfirmDialog(
						DetallePersonal.this,
						"\u00bfSeguro que deseas activar a este trabajador?",
						"Confirmar activaci\u00f3n",
						JOptionPane.YES_NO_OPTION
					);

					if (opcion != JOptionPane.YES_OPTION) {
						return;
						}
					
				
						logueado.setEstado(true);
						Movistar.getInstance().guardarDatos();
						JOptionPane.showMessageDialog(
							DetallePersonal.this,
							"Empleado activado.",
							"Listo",
							JOptionPane.INFORMATION_MESSAGE
						);
						dispose();
					}
			}
		});
		
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(panel, GroupLayout.DEFAULT_SIZE, 349, Short.MAX_VALUE)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.TRAILING, false)
						.addComponent(panel_1, Alignment.LEADING, 0, 0, Short.MAX_VALUE)
						.addComponent(panel_2, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE))
					.addContainerGap(51, Short.MAX_VALUE))
				.addGroup(Alignment.TRAILING, gl_contentPanel.createSequentialGroup()
					.addContainerGap(184, Short.MAX_VALUE)
					.addComponent(btnNewButton)
					.addContainerGap())
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 71, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_2, GroupLayout.PREFERRED_SIZE, 358, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addComponent(btnNewButton))
		);
		
		JLabel lblNewLabel_1 = new JLabel("Tipo de Trabajador");
		
		textTipo = new JTextField();
		textTipo.setText((logueado instanceof Comercial) ? "Comercial" : "Administrativo");
		textTipo.setEditable(false);
		textTipo.setColumns(10);
		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNewLabel_1)
						.addComponent(textTipo, GroupLayout.PREFERRED_SIZE, 188, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(104, Short.MAX_VALUE))
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel_1)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(textTipo, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(9, Short.MAX_VALUE))
		);
		panel_1.setLayout(gl_panel_1);
		
		JLabel lblNewLabel = new JLabel("Detalles Empleado");
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNewLabel)
					.addContainerGap(463, Short.MAX_VALUE))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(27)
					.addComponent(lblNewLabel)
					.addContainerGap(28, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Guardar Cambios");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String nombre = textNombre.getText().trim();
						String apellido = textApellido.getText().trim();
						String correo = textCorreo.getText().trim();

						if (nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty()) {
							JOptionPane.showMessageDialog(
								DetallePersonal.this,
								"Completa nombre, apellido y correo antes de guardar.",
								"Campos vacíos",
								JOptionPane.WARNING_MESSAGE
							);
							return;
						}

						logueado.setNombre(nombre);
						logueado.setApellidos(apellido);
						logueado.setCorreo(correo);
						Movistar.getInstance().guardarDatos();
						JOptionPane.showMessageDialog(DetallePersonal.this, "Cambios Guardados");
						dispose();

					}
				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar");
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
}
