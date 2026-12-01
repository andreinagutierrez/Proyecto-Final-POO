package visual;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Administrativo;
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

public class ListarPersonal extends JDialog {

	private JPanel contentPane;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTable tablePersonal;
	private JRadioButton rdbtnAdm;
	private JRadioButton rdbtnComercial;
	private JRadioButton rdbtnTodos;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ListarPersonal frame = new ListarPersonal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	private static DefaultTableModel model;
	private static Object[] columnas;

	/**
	 * Create the frame.
	 */
	public ListarPersonal() {
		setTitle("Base de Datos");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 523, 488);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(ListarPersonal.class.getResource("/images/logomini.png")));
		lblNewLabel.setBounds(93, 11, 75, 57);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Listado Del Personal");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1.setBounds(178, 29, 179, 17);
		contentPane.add(lblNewLabel_1);

		rdbtnTodos = new JRadioButton("Todos");
		rdbtnTodos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarPersonal("Todos");
			}
		});
		rdbtnTodos.setSelected(true);
		buttonGroup.add(rdbtnTodos);
		rdbtnTodos.setBounds(93, 75, 97, 23);
		contentPane.add(rdbtnTodos);

		rdbtnComercial = new JRadioButton("Comercial");
		rdbtnComercial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarPersonal("Comercial");
			}
		});
		buttonGroup.add(rdbtnComercial);
		rdbtnComercial.setBounds(205, 75, 109, 23);
		contentPane.add(rdbtnComercial);

		rdbtnAdm = new JRadioButton("Administrativo");
		rdbtnAdm.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				cargarPersonal("Administrativo");
			}
		});
		buttonGroup.add(rdbtnAdm);
		rdbtnAdm.setBounds(329, 75, 109, 23);
		contentPane.add(rdbtnAdm);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(37, 116, 445, 277);
		contentPane.add(scrollPane);

		tablePersonal = new JTable();
		scrollPane.setViewportView(tablePersonal);

		model = new DefaultTableModel();
		String[] headers = {"ID", "Cédula", "Nombre", "Apellidos", "Tipo", "Usuario"};
		model.setColumnIdentifiers(headers);
		tablePersonal.setModel(model);

		cargarPersonal("Todos");

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		btnCancelar.setBounds(408, 415, 89, 23);
		contentPane.add(btnCancelar);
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
