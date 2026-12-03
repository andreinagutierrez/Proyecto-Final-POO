package visual;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Administrativo;
import logico.Cliente;
import logico.Comercial;
import logico.Movistar;
import logico.Personal;

import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;
import javax.swing.border.TitledBorder;

public class ListarPersonal extends JDialog {

	private JPanel contentPane;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTable tablePersonal;
	private JRadioButton rdbtnAdm;
	private JRadioButton rdbtnComercial;
	private JRadioButton rdbtnTodos;


	private static DefaultTableModel model;
	private static Object[] columnas;
	private JPanel panel;
	private JPanel panel_1;
	private JButton btnMostrar;

	/**
	 * Create the frame.
	 */
	public ListarPersonal() {
		setTitle("Base de Datos");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 640, 584);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.inactiveCaptionBorder);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 159, 600, 313);
		contentPane.add(scrollPane);

		tablePersonal = new JTable();
		scrollPane.setViewportView(tablePersonal);

		model = new DefaultTableModel();
		String[] headers = {"ID", "C\u00e9dula", "Nombre", "Apellidos", "Tipo", "Usuario"};
		model.setColumnIdentifiers(headers);
		tablePersonal.setModel(model);

		cargarPersonal("Todos");

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCancelar.setBackground(Color.RED);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setBounds(515, 499, 97, 25);
		contentPane.add(btnCancelar);
		
		panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(0, 0, 622, 85);
		contentPane.add(panel);
		panel.setLayout(null);
		
				JLabel lblNewLabel = new JLabel("New label");
				lblNewLabel.setBounds(12, 18, 60, 51);
				panel.add(lblNewLabel);
				lblNewLabel.setIcon(new ImageIcon(ListarPersonal.class.getResource("/images/movistar_Blanco.png")));
				
						JLabel lblNewLabel_1 = new JLabel("Listado Del Personal");
						lblNewLabel_1.setBounds(84, 18, 250, 46);
						panel.add(lblNewLabel_1);
						lblNewLabel_1.setForeground(SystemColor.text);
						lblNewLabel_1.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 18));
						
						panel_1 = new JPanel();
						panel_1.setBackground(SystemColor.inactiveCaptionBorder);
						panel_1.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
						panel_1.setBounds(12, 98, 598, 48);
						contentPane.add(panel_1);
						panel_1.setLayout(null);
						
								rdbtnTodos = new JRadioButton("Todos");
								rdbtnTodos.setFont(new Font("Tahoma", Font.BOLD, 15));
								rdbtnTodos.setBackground(SystemColor.inactiveCaptionBorder);
								rdbtnTodos.setBounds(22, 16, 97, 23);
								panel_1.add(rdbtnTodos);
								rdbtnTodos.addActionListener(new ActionListener() {
									public void actionPerformed(ActionEvent arg0) {
										cargarPersonal("Todos");
									}
								});
								rdbtnTodos.setSelected(true);
								buttonGroup.add(rdbtnTodos);
								
										rdbtnComercial = new JRadioButton("Comercial");
										rdbtnComercial.setBackground(SystemColor.inactiveCaptionBorder);
										rdbtnComercial.setFont(new Font("Tahoma", Font.BOLD, 15));
										rdbtnComercial.setBounds(229, 16, 109, 23);
										panel_1.add(rdbtnComercial);
										rdbtnComercial.addActionListener(new ActionListener() {
											public void actionPerformed(ActionEvent arg0) {
												cargarPersonal("Comercial");
											}
										});
										buttonGroup.add(rdbtnComercial);
										
												rdbtnAdm = new JRadioButton("Administrativo");
												rdbtnAdm.setFont(new Font("Tahoma", Font.BOLD, 15));
												rdbtnAdm.setBackground(SystemColor.inactiveCaptionBorder);
												rdbtnAdm.setBounds(440, 16, 139, 23);
												panel_1.add(rdbtnAdm);
												rdbtnAdm.addActionListener(new ActionListener() {
													public void actionPerformed(ActionEvent arg0) {
														cargarPersonal("Administrativo");
													}
												});
												buttonGroup.add(rdbtnAdm);
												btnMostrar = new JButton("Mostrar");
												btnMostrar.setForeground(Color.WHITE);
												btnMostrar.setFont(new Font("Tahoma", Font.BOLD, 14));
												btnMostrar.setBackground(SystemColor.textHighlight);
												btnMostrar.setBounds(409, 498, 97, 25);
												contentPane.add(btnMostrar);
												btnMostrar.addActionListener(new ActionListener() {
													public void actionPerformed(ActionEvent e) {
														int filaVista = tablePersonal.getSelectedRow();
														if (filaVista < 0) {
															javax.swing.JOptionPane.showMessageDialog(
																ListarPersonal.this,
																"Selecciona un empleado en la tabla.",
																"Aviso",
																javax.swing.JOptionPane.WARNING_MESSAGE
															);
															return;
														}

														int filaModelo = tablePersonal.convertRowIndexToModel(filaVista);
														int idEmpleado = Integer.parseInt(model.getValueAt(filaModelo, 0).toString());
														Personal selec = Movistar.getInstance().buscarEmpleado(idEmpleado);

														if (selec == null) {
															javax.swing.JOptionPane.showMessageDialog(
																ListarPersonal.this,
																"No se encontró el empleado seleccionado.",
																"Error",
																javax.swing.JOptionPane.ERROR_MESSAGE
															);
															return;
														}
														DetallePersonal dialog = new DetallePersonal(selec);
														 dialog.setModal(true);
														 dialog.setVisible(true);
														 cargarPersonal("Todos");
													}
												});
												
	}

	
	private void cargarPersonal(String filtro) {
		// TODO Auto-generated method stub
		model.setRowCount(0);
		columnas = new Object[model.getColumnCount()];

		for (Personal p : Movistar.getInstance().getLosEmpleados()) {
			boolean mostrar = false;

			if (filtro.equals("Todos")) {
				mostrar = true;
			} else if (filtro.equals("Comercial") && p instanceof Comercial) {
				mostrar = true;
			} else if (filtro.equals("Administrativo") && p instanceof Administrativo) {
				mostrar = true;
			}

			if(mostrar) {
				columnas[0] = p.getId();
				columnas[1] = p.getCedula();
				columnas[2] = p.getNombre();
				columnas[3] = p.getApellidos();
				columnas[4] = p.getTipo(); 
				columnas[5] = p.getUsuario();
				model.addRow(columnas);
			}
		}
	}
}
