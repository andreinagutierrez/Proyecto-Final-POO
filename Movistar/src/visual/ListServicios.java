package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cable;
import logico.Comercial;
import logico.Internet;
import logico.Movistar;
import logico.Servicio;

import java.awt.SystemColor;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class ListServicios extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table_Servicios;
	private JTable table_Servicios_1;
	private JButton btnModificar;
	private JButton btnEliminar;
	public static DefaultTableModel model;
	public static Object row[];
	private Servicio servicio = null;

	/**
	 * Create the dialog.
	 */
	public ListServicios() {
		setTitle("Listado de Servicios");
		setBounds(100, 100, 602, 395);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JPanel panel = new JPanel();
			panel.setBackground(SystemColor.textHighlight);
			panel.setBounds(0, 0, 584, 71);
			contentPanel.add(panel);
			panel.setLayout(null);
			{
				JLabel lblNewLabel = new JLabel("Cat\u00E1logo de Servicios");
				lblNewLabel.setForeground(SystemColor.text);
				lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
				lblNewLabel.setBounds(12, 13, 202, 45);
				panel.add(lblNewLabel);
			}
		}
		{
			JPanel panel = new JPanel();
			panel.setBounds(10, 84, 562, 216);
			contentPanel.add(panel);
			panel.setLayout(new BorderLayout(0, 0));
			
			table_Servicios = new JTable();
			table_Servicios.setBackground(SystemColor.text);
			table_Servicios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			panel.add(table_Servicios, BorderLayout.CENTER);
			
			JScrollPane scrollPaneServicios = new JScrollPane();
			scrollPaneServicios.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			panel.add(scrollPaneServicios, BorderLayout.NORTH);
			{
				String headers[] = {"ID","Nombre","Tipo","Precio"};
				model = new DefaultTableModel();
				model.setColumnIdentifiers(headers);
				table_Servicios_1 = new JTable();
				table_Servicios_1.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						int index = -1;
						index = table_Servicios_1.getSelectedRow();
						if(index > -1) {
							btnModificar.setEnabled(true);
							btnEliminar.setEnabled(true);
							int codigo = (int) table_Servicios_1.getValueAt(index, 0);
							 servicio = Movistar.getInstance().buscarServicio(codigo);							 
						} else {
							JOptionPane.showMessageDialog(null, "Selecciona un Servicio");
					        return;
						}
					}
				});
				table_Servicios_1.setForeground(SystemColor.menuText);
				table_Servicios_1.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
				table_Servicios_1.setBackground(SystemColor.text);
				
				table_Servicios_1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				table_Servicios_1.setModel(model);
				table_Servicios_1.setDefaultEditor(Object.class, null);
				
				table_Servicios_1.getColumnModel().getColumn(0).setPreferredWidth(40);   
				table_Servicios_1.getColumnModel().getColumn(1).setPreferredWidth(120);  
				table_Servicios_1.getColumnModel().getColumn(2).setPreferredWidth(120);  
				table_Servicios_1.getColumnModel().getColumn(3).setPreferredWidth(80);
				
				scrollPaneServicios.setViewportView(table_Servicios_1);
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnModificar = new JButton("Modificar");
				btnModificar.setEnabled(false);
				btnModificar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						GestionDeServicios act = new GestionDeServicios(servicio);
						act.setModal(true);
						act.setLocationRelativeTo(null); 
						act.setVisible(true);
					}
				});
				if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Comercial) {
					btnModificar.setVisible(false);
				}
				btnModificar.setForeground(SystemColor.text);
				btnModificar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
				btnModificar.setBackground(SystemColor.textHighlight);
				btnModificar.setActionCommand("OK");
				buttonPane.add(btnModificar);
				getRootPane().setDefaultButton(btnModificar);
			}
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int index = table_Servicios_1.getSelectedRow();
						if (index == -1) {
							JOptionPane.showMessageDialog(null, "Selecciona un servicio");
							return;
						}
						int id = (int) table_Servicios_1.getValueAt(index, 0);
						String nombre = (String) table_Servicios_1.getValueAt(index, 1);

						int opcion = JOptionPane.showConfirmDialog(null,
								"\u00BFEliminar el servicio " + nombre + "?", "Confirmar",
								JOptionPane.YES_NO_OPTION);
						if (opcion != JOptionPane.YES_OPTION) {
							return;
						}

						if (Movistar.getInstance().eliminarServicio(id)) {
							Movistar.getInstance().guardarDatos();
							servicio = null;
							loadServicios();
							btnModificar.setEnabled(false);
							btnEliminar.setEnabled(false);
							JOptionPane.showMessageDialog(null, "Servicio eliminado");
						} else {
							JOptionPane.showMessageDialog(null,
									"No se pudo eliminar el servicio. Puede que alg\u00FAn plan lo tenga incluido.");
						}
					}
				});
				if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Comercial) {
					btnEliminar.setVisible(false);
				}
				btnEliminar.setEnabled(false);
				btnEliminar.setBackground(Color.RED);
				btnEliminar.setForeground(SystemColor.text);
				btnEliminar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
				btnEliminar.setActionCommand("Cancel");
				buttonPane.add(btnEliminar);
			}
		}
		loadServicios();
	}
	
	public void loadServicios() {
	    model.setRowCount(0);
	    row = new Object[model.getColumnCount()];
	    for (Servicio aux : Movistar.getInstance().listarServicios()) {
	            row[0] = aux.getId();
	            row[1] = aux.getNombre();
	            String tipo;
	            if (aux instanceof Cable) {
	                tipo = "Cable";
	            } else if (aux instanceof Internet) {
	                tipo = "Internet";
	            } else {
	                tipo = "Teléfono";
	            }
	            row[2] = tipo;
	            row[3] = aux.calcularPrecio();
	            model.addRow(row);
	    }
	}
}
