package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Administrativo;
import logico.Cable;
import logico.Comercial;
import logico.Internet;
import logico.Movistar;
import logico.Plan;
import logico.Servicio;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Font;
import java.awt.Color;

public class GestionDePlanes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtID;
	private JTextField txtNombre;
	private JTextField txtPrecio;
	private JButton btnAgregar;
	private JButton btnQuitar;
	public static DefaultTableModel modelDisp;
	public static DefaultTableModel modelPlan;
	public static DefaultTableModel modelLista;
	public static Object row[];
	private ArrayList<Servicio> PaquetePlan = new ArrayList<>();
	private JTable table_Plan_Lista;
	private JTable table_Serv_Disp;
	private JTable table_Serv_Plan;
	private JTextField txtBusqueda;
	private JTable table_Plan_List;
	private JLabel lblCtotal;
	private JLabel lblServiciosPlan;
	private JLabel lblTituloPlan;
	private JButton btnLimpiar;
	private JButton btnModificar;
	private JButton btnBuscar;
	private JButton btnRegistrar;
	private JButton btnEliminar;
	private Plan plan = null;
	
	/**
	 * Create the dialog.
	 */
	public GestionDePlanes(Plan aux) {
		plan = aux;
		setBounds(100, 100, 578, 604);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setFont(new Font("Tahoma", Font.BOLD, 13));
		tabbedPane.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.add(tabbedPane, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.inactiveCaptionBorder);
		if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Administrativo) {
			tabbedPane.addTab("Registrar Planes", null, panel, null);
			panel.setLayout(null);
		}
		
		
		JLabel lblNewLabel = new JLabel("ID:");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel.setBounds(12, 74, 26, 16);
		panel.add(lblNewLabel);
		
		txtID = new JTextField();
		txtID.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtID.setEditable(false);
		txtID.setBounds(12, 103, 104, 34);
		panel.add(txtID);
		txtID.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_1.setBounds(246, 74, 56, 16);
		panel.add(lblNewLabel_1);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(246, 103, 269, 34);
		panel.add(txtNombre);
		txtNombre.setColumns(10);
		
		JPanel panel_Servicios = new JPanel();
		panel_Servicios.setBounds(12, 194, 206, 201);
		panel.add(panel_Servicios);
		panel_Servicios.setLayout(new BorderLayout(0, 0));
		
		table_Serv_Disp = new JTable();
		table_Serv_Disp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		panel_Servicios.add(table_Serv_Disp, BorderLayout.CENTER);
		
		JScrollPane scrollPane_Disponible = new JScrollPane();
		scrollPane_Disponible.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		panel_Servicios.add(scrollPane_Disponible, BorderLayout.NORTH);
		{
			String headers[] = {"ID","Nombre","Tipo","Precio"};
			modelDisp = new DefaultTableModel();
			modelDisp.setColumnIdentifiers(headers);		
			table_Serv_Disp = new JTable();
			
			table_Serv_Disp.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table_Serv_Disp.setModel(modelDisp);
			table_Serv_Disp.setDefaultEditor(Object.class, null);
			
			table_Serv_Disp.getColumnModel().getColumn(0).setPreferredWidth(40);   
			table_Serv_Disp.getColumnModel().getColumn(1).setPreferredWidth(120);  
			table_Serv_Disp.getColumnModel().getColumn(2).setPreferredWidth(120);  
			table_Serv_Disp.getColumnModel().getColumn(3).setPreferredWidth(80);
			
			scrollPane_Disponible.setViewportView(table_Serv_Disp);
		}
		
		btnAgregar = new JButton(">");
		btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnAgregar.setBackground(SystemColor.textHighlight);
		btnAgregar.setForeground(SystemColor.text);
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = -1;
				index = table_Serv_Disp.getSelectedRow();
				if(index == -1) {
					JOptionPane.showMessageDialog(null, "Selecciona un Servicio");
			        return;
				}
				 int codigo = (int) table_Serv_Disp.getValueAt(index, 0);
				 Servicio s = Movistar.getInstance().buscarServicio(codigo);
				 if(s != null) {
					 PaquetePlan.add(s);
					 loadServicios();
					 loadServicioPlan();
					 actualizarTotal();
				 }
			}
		});
		btnAgregar.setBounds(230, 257, 72, 25);
		panel.add(btnAgregar);
		
		btnQuitar = new JButton("<");
		btnQuitar.setBackground(SystemColor.textHighlight);
		btnQuitar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnQuitar.setForeground(SystemColor.text);
		btnQuitar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table_Serv_Plan.getSelectedRow();
				if(index == -1) {
					JOptionPane.showMessageDialog(null, "Selecciona un servicio del plan");
			        return;
				}
				PaquetePlan.remove(index);
				loadServicios();
				loadServicioPlan();
				actualizarTotal();
			}
		});
		btnQuitar.setBounds(229, 317, 73, 25);
		panel.add(btnQuitar);
		
		JPanel panel_Plan = new JPanel();
		panel_Plan.setBounds(315, 194, 206, 201);
		panel.add(panel_Plan);
		panel_Plan.setLayout(new BorderLayout(0, 0));
		
		table_Serv_Plan = new JTable();
		table_Serv_Plan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		panel_Plan.add(table_Serv_Plan, BorderLayout.CENTER);
		
		JScrollPane scrollPane_Plan = new JScrollPane();
		scrollPane_Plan.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		panel_Plan.add(scrollPane_Plan, BorderLayout.NORTH);
		{
			String headers[] = {"ID","Nombre","Tipo","Precio"};
			modelPlan = new DefaultTableModel();
			modelPlan.setColumnIdentifiers(headers);
			table_Serv_Plan = new JTable();
			
			table_Serv_Plan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table_Serv_Plan.setModel(modelPlan);
			table_Serv_Plan.setDefaultEditor(Object.class, null);
			
			table_Serv_Plan.getColumnModel().getColumn(0).setPreferredWidth(40);   
			table_Serv_Plan.getColumnModel().getColumn(1).setPreferredWidth(120);  
			table_Serv_Plan.getColumnModel().getColumn(2).setPreferredWidth(120);  
			table_Serv_Plan.getColumnModel().getColumn(3).setPreferredWidth(80);  
			
			scrollPane_Plan.setViewportView(table_Serv_Plan);
		}
		
		JLabel lblNewLabel_2 = new JLabel("Servicios Disponibles:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_2.setBounds(12, 165, 140, 16);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Servicicios en Plan:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_3.setBounds(315, 165, 150, 16);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Precio:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_4.setBounds(315, 420, 45, 16);
		panel.add(lblNewLabel_4);
		
		txtPrecio = new JTextField();
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(371, 411, 150, 34);
		panel.add(txtPrecio);
		txtPrecio.setColumns(10);
		
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
		btnRegistrar.setForeground(SystemColor.text);
		btnRegistrar.setBackground(SystemColor.textHighlight);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = txtNombre.getText().trim();
		        if (nombre.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Escribe el nombre del plan");
		            return;
		        }
		        if (PaquetePlan.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "El plan no tiene servicios");
		            return;
		        }
		        
		        if (plan != null) {
		        	plan.setNombre(nombre);
		        	plan.getServiciosIncluidos().clear();
		        	for (Servicio s : PaquetePlan) {
		        		plan.agregarServicio(s);
		        	}
		        	Movistar.getInstance().guardarDatos();
		        	JOptionPane.showMessageDialog(null, "Plan modificado");
		        	dispose();
		        	return;
		        }

		        int id = Integer.parseInt(txtID.getText());
		        Plan plan = new Plan(id, nombre);
		        for (Servicio s : PaquetePlan) {
		            plan.agregarServicio(s);
		        }

		        if (!Movistar.getInstance().registrarPlan(plan)) {
		            JOptionPane.showMessageDialog(null, "No se pudo registrar el plan");
		            return;
		        }
		        Movistar.getInstance().guardarDatos();

		        String precio = String.format("%.2f", plan.calcularPrecio());
		        PaquetePlan.clear();
		        txtNombre.setText("");
		        loadServicios();
		        loadPlanes();
		        loadServicioPlan();
		        actualizarTotal();
		        txtID.setText(String.valueOf(siguienteId()));
		        
		        JOptionPane.showMessageDialog(null,
		                "Plan registrado\nID: " + id + "\nPrecio: " + precio,
		                "Información", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		
		btnRegistrar.setBounds(417, 473, 104, 39);
		panel.add(btnRegistrar);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.inactiveCaptionBorder);
		tabbedPane.addTab("Lista de Planes", null, panel_1, null);
		panel_1.setLayout(null);
		
		JPanel panelListaPlan = new JPanel();
		panelListaPlan.setBounds(12, 155, 516, 284);
		panel_1.add(panelListaPlan);
		panelListaPlan.setLayout(new BorderLayout(0, 0));
		
		table_Plan_List = new JTable();
		table_Plan_List.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		panelListaPlan.add(table_Plan_List, BorderLayout.CENTER);
		
		JScrollPane scrollPane_List = new JScrollPane();
		scrollPane_List.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		panelListaPlan.add(scrollPane_List, BorderLayout.NORTH);
		{
			String headers[] = {"ID","Nombre","Servicios","Cant","Precio"};
			modelLista = new DefaultTableModel();
			modelLista.setColumnIdentifiers(headers);
			table_Plan_Lista = new JTable();
			table_Plan_Lista.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int index = table_Plan_Lista.getSelectedRow();
					if(index > -1) {
						btnModificar.setEnabled(true);
						btnEliminar.setEnabled(true);
					} else {
						JOptionPane.showMessageDialog(null, "Selecciona un Servicio");
				        return;
					}
				}
			});
			
			table_Plan_Lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table_Plan_Lista.setModel(modelLista);
			table_Plan_Lista.setDefaultEditor(Object.class, null);
			
			table_Plan_Lista.getColumnModel().getColumn(0).setPreferredWidth(40);   
			table_Plan_Lista.getColumnModel().getColumn(1).setPreferredWidth(120);  
			table_Plan_Lista.getColumnModel().getColumn(2).setPreferredWidth(240);  
			table_Plan_Lista.getColumnModel().getColumn(3).setPreferredWidth(50);   
			table_Plan_Lista.getColumnModel().getColumn(4).setPreferredWidth(80);   
			
			scrollPane_List.setViewportView(table_Plan_Lista);			
		}
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setEnabled(false);
		btnEliminar.setBackground(Color.RED);
		btnEliminar.setForeground(SystemColor.text);
		btnEliminar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table_Plan_Lista.getSelectedRow();
		        if (index == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un plan");
		            return;
		        }
		        int id = (int) table_Plan_Lista.getValueAt(index, 0);
		        String nombre = (String) table_Plan_Lista.getValueAt(index, 1);

		        int opcion = JOptionPane.showConfirmDialog(null,
		                "¿Eliminar el plan " + nombre + "?", "Confirmar",
		                JOptionPane.YES_NO_OPTION);
		        if (opcion != JOptionPane.YES_OPTION) {
		            return;
		        }

		        if (Movistar.getInstance().eliminarPlan(id)) {
		            Movistar.getInstance().guardarDatos();
		            loadPlanes();
		            txtID.setText(String.valueOf(siguienteId()));
		            JOptionPane.showMessageDialog(null, "Plan eliminado");
		        } else {
		            JOptionPane.showMessageDialog(null,
		                    "No se pudo eliminar el plan. Puede que alguién cliente lo tenga contratado.");
		        }
		    }
		});
		if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Comercial) {
			btnEliminar.setVisible(false);
		}
		btnEliminar.setBounds(426, 469, 102, 35);
		panel_1.add(btnEliminar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.setEnabled(false);
		btnModificar.setBackground(SystemColor.textHighlight);
		btnModificar.setForeground(SystemColor.text);
		btnModificar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = table_Plan_Lista.getSelectedRow();
		        if (index == -1) {
		            JOptionPane.showMessageDialog(null, "Selecciona un plan");
		            return;
		        }
		        int id = (int) table_Plan_Lista.getValueAt(index, 0);
		        Plan plan = Movistar.getInstance().buscarPlan(id);
		        if (plan != null) {
		            GestionDePlanes dialog = new GestionDePlanes(plan);
		            dialog.setModal(true);
		            dialog.setVisible(true);
		            loadPlanes();
		        }
			}
		});
		if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Comercial) {
			btnModificar.setVisible(false);
		}
		btnModificar.setBounds(12, 469, 102, 35);
		panel_1.add(btnModificar);
		
		JPanel panelCatalogo = new JPanel();
		panelCatalogo.setBackground(SystemColor.textHighlight);
		panelCatalogo.setBounds(0, 0, 545, 73);
		panel_1.add(panelCatalogo);
		panelCatalogo.setLayout(null);
		
		JLabel lblNewLabel_7 = new JLabel("Cat\u00E1logo de Planes");
		lblNewLabel_7.setForeground(SystemColor.text);
		lblNewLabel_7.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblNewLabel_7.setBounds(12, 13, 171, 47);
		panelCatalogo.add(lblNewLabel_7);
		
		lblCtotal = new JLabel("Total: 0");
		lblCtotal.setForeground(SystemColor.text);
		lblCtotal.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblCtotal.setBounds(386, 13, 66, 47);
		panelCatalogo.add(lblCtotal);
		
		txtBusqueda = new JTextField();
		txtBusqueda.setBounds(12, 101, 413, 29);
		panel_1.add(txtBusqueda);
		txtBusqueda.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadPlanes(txtBusqueda.getText());
		        if (modelLista.getRowCount() == 0) {
		            JOptionPane.showMessageDialog(null, "No se encontraron planes");
		        }
			}
		});
		btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnBuscar.setBackground(SystemColor.textHighlight);
		btnBuscar.setForeground(SystemColor.text);
		btnBuscar.setBounds(437, 101, 91, 29);
		panel_1.add(btnBuscar);
		
		txtID.setText(String.valueOf(siguienteId()));
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlight);
		panel_2.setBounds(0, 0, 544, 58);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		lblTituloPlan = new JLabel("Creaci\u00F3n de Plan");
		lblTituloPlan.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblTituloPlan.setForeground(SystemColor.text);
		lblTituloPlan.setBounds(12, 13, 364, 32);
		panel_2.add(lblTituloPlan);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				PaquetePlan.clear();
		        txtNombre.setText("");
		        loadServicios();
		        loadServicioPlan();
		        actualizarTotal();
			}
		});
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
		btnLimpiar.setBackground(SystemColor.activeCaption);
		btnLimpiar.setBounds(12, 473, 104, 39);
		panel.add(btnLimpiar);
		
		lblServiciosPlan = new JLabel("Servicios en el plan: 0");
		lblServiciosPlan.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblServiciosPlan.setBounds(12, 420, 159, 16);
		panel.add(lblServiciosPlan);
		
		if (plan != null) {
			txtID.setText(String.valueOf(plan.getId()));
			txtNombre.setText(plan.getNombre());
			PaquetePlan.addAll(plan.getServiciosIncluidos());
			lblTituloPlan.setText("Actualización de Plan");
			btnRegistrar.setText("Modificar");
			tabbedPane.setTitleAt(0, "Modificar Plan");
			tabbedPane.setEnabledAt(1, false);
			tabbedPane.setSelectedIndex(0);
		}
		
	    loadServicios();
	    loadPlanes();
	    loadServicioPlan();
	    actualizarTotal();
	}
	
	public void loadServicios() {
	    modelDisp.setRowCount(0);
	    row = new Object[modelDisp.getColumnCount()];
	    for (Servicio aux : Movistar.getInstance().listarServicios()) {
	        if (!PaquetePlan.contains(aux)) {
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
	            modelDisp.addRow(row);
	        }
	    }
	}
	
	public void loadServicioPlan() {
		modelPlan.setRowCount(0);
		row = new Object[modelPlan.getColumnCount()];
		for(Servicio aux: PaquetePlan) {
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
			  modelPlan.addRow(row);
		}
	}
	
	private void actualizarTotal() {
	    double total = 0;
	    for (Servicio s : PaquetePlan) {
	        total += s.calcularPrecio();
	    }
	    if(PaquetePlan.size() >= 2) {
	    	total = total * 0.9;
	    }
	    txtPrecio.setText(String.format("%.2f", total));
	    lblServiciosPlan.setText("Servicios en el plan: " + PaquetePlan.size());
	}
	
	private int siguienteId() {
	    int max = 0;
	    for (Plan p : Movistar.getInstance().getLosPlanes()) {
	        if (p.getId() > max) {
	            max = p.getId();
	        }
	    }
	    return max + 1;
	}
	
	public void loadPlanes() {
	    loadPlanes("");
	}

	public void loadPlanes(String filtro) {
	    modelLista.setRowCount(0);
	    row = new Object[modelLista.getColumnCount()];
	    String f = filtro.trim().toLowerCase();
	    for (Plan p : Movistar.getInstance().getLosPlanes()) {
	        String tipos = obtenerTiposServicios(p);
	        boolean coincide = f.isEmpty() || String.valueOf(p.getId()).equals(f) || p.getNombre().toLowerCase().contains(f) || tipos.toLowerCase().contains(f);
	        if (coincide) {
	            row[0] = p.getId();
	            row[1] = p.getNombre();
	            row[2] = tipos;
	            row[3] = p.getServiciosIncluidos().size();
	            row[4] = String.format("%.2f", p.calcularPrecio());
	            modelLista.addRow(row);
	        }
	    }
	    lblCtotal.setText("Total: " + modelLista.getRowCount());
	}

	private String obtenerTiposServicios(Plan p) {
	    StringBuilder sb = new StringBuilder();
	    for (Servicio s : p.getServiciosIncluidos()) {
	        if (sb.length() > 0) {
	            sb.append(", ");
	        }
	        sb.append(s.getClass().getSimpleName());
	    }
	    return sb.toString();
	}
}
