package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.Font;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cable;
import logico.Internet;
import logico.Movistar;
import logico.Servicio;
import logico.Telefono;

import java.awt.CardLayout;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.SystemColor;

public class GestionDeServicios extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtID_Servicio;
	private JTextField txtNombreServicio;
	private JTextField txtPrecio;
	private JPanel panelCambiante;
	private JPanel panelCambiante_1;
	private JComboBox comboBox_Tipo;
	private JComboBox comboBox_Tipo_Internet;
	private JTextField txtCantidad_Canales;
	private JTextField txtVelocidad_Subida;
	private JTextField txtVelocidad_Bajada;
	private JTextField txtNumTelefonico;
	private JTextField txtCantMinutos;
	private JTable table;
	public static DefaultTableModel model;
	public static Object row[];
	private Servicio servicio = null;
	private JButton btnRegistrar;


	/**
	 * Create the dialog.
	 */
	public GestionDeServicios(Servicio aux) {
		setTitle("Gestor de Servicios");
		if(aux != null) {
			servicio = aux;
			setTitle("Gestión de Servicios");
		} else {
			setTitle("Gestión de Servicios");
		}
		setBounds(100, 100, 592, 470);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			String headers[] = {"ID","Nombre","Tipo","Precio"};
			model = new DefaultTableModel();
			model.setColumnIdentifiers(headers);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("Datos de Servicio");
			lblNewLabel_1.setBounds(10, 90, 166, 16);
			lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
			contentPanel.add(lblNewLabel_1);
		}
		{
			JLabel lblNewLabel_2 = new JLabel("ID:");
			lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 13));
			lblNewLabel_2.setBounds(10, 127, 22, 16);
			contentPanel.add(lblNewLabel_2);
		}
		
		txtID_Servicio = new JTextField();
		txtID_Servicio.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtID_Servicio.setBackground(SystemColor.window);
		txtID_Servicio.setBounds(10, 156, 74, 30);
		txtID_Servicio.setEditable(false);
		contentPanel.add(txtID_Servicio);
		txtID_Servicio.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Nombre:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_3.setBounds(96, 127, 56, 16);
		contentPanel.add(lblNewLabel_3);
		
		txtNombreServicio = new JTextField();
		txtNombreServicio.setBounds(96, 156, 272, 30);
		contentPanel.add(txtNombreServicio);
		txtNombreServicio.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Tipo:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_4.setBounds(380, 127, 39, 16);
		contentPanel.add(lblNewLabel_4);
		
		comboBox_Tipo = new JComboBox();
		comboBox_Tipo.setBackground(SystemColor.window);
		comboBox_Tipo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String tipoSeleccionado = (String) comboBox_Tipo.getSelectedItem();
				CardLayout cl = (CardLayout) panelCambiante_1.getLayout();
				cl.show(panelCambiante_1, tipoSeleccionado);
			}
		});
		comboBox_Tipo.setModel(new DefaultComboBoxModel(new String[] {"<<Seleccione>>", "Teléfono", "Cable", "Internet"}));
		comboBox_Tipo.setBounds(380, 156, 179, 30);
		contentPanel.add(comboBox_Tipo);
		
		JLabel lblNewLabel_6 = new JLabel("Precio:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_6.setBounds(10, 311, 49, 16);
		contentPanel.add(lblNewLabel_6);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(58, 300, 130, 38);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);
		
		btnRegistrar = new JButton("Registrar Servicio");
		btnRegistrar.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 13));
		btnRegistrar.setBackground(new Color(0x0B6CF5));
		btnRegistrar.setForeground(SystemColor.textHighlightText);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = txtNombreServicio.getText().trim();
		        String tipo = (String) comboBox_Tipo.getSelectedItem();

		        if (nombre.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Escribe el nombre del servicio");
		            return;
		        }
		        if (tipo.equals("<<Seleccione>>")) {
		            JOptionPane.showMessageDialog(null, "Selecciona el tipo de servicio");
		            return;
		        }

		        try {
		        	if (servicio != null) {
		        		double nuevoPrecio = Double.parseDouble(txtPrecio.getText().trim());
		        		if (servicio instanceof Cable) {
		        			int canales = Integer.parseInt(txtCantidad_Canales.getText().trim());
		        			((Cable) servicio).setCantCanales(canales);
		        		} else if (servicio instanceof Internet) {
		        			int subida = Integer.parseInt(txtVelocidad_Subida.getText().trim());
		        			int bajada = Integer.parseInt(txtVelocidad_Bajada.getText().trim());
		        			Internet i = (Internet) servicio;
		        			i.setVelocidadSubida(subida);
		        			i.setVelocidadBajada(bajada);
		        			i.setTipo((String) comboBox_Tipo_Internet.getSelectedItem());
		        		} else {
		        			String numero = txtNumTelefonico.getText().trim();
		        			if (numero.isEmpty()) {
		        				JOptionPane.showMessageDialog(null, "Escribe el n\u00FAmero telef\u00F3nico");
		        				return;
		        			}
		        			int minutos = Integer.parseInt(txtCantMinutos.getText().trim());
		        			Telefono t = (Telefono) servicio;
		        			t.setNumTelefono(numero);
		        			t.setCantMinutos(minutos);
		        		}
		        		servicio.setNombre(nombre);
		        		servicio.setPrecioIndividual(nuevoPrecio);
		        		Movistar.getInstance().guardarDatos();
		        		loadServicios();
		        		JOptionPane.showMessageDialog(null, "Servicio modificado");
		        		dispose();
		        		return;
		        	}
		            int id = Integer.parseInt(txtID_Servicio.getText());
		            double precioBase = Double.parseDouble(txtPrecio.getText().trim());
		            Servicio nuevo;

		            if (tipo.equals("Cable")) {
		                int canales = Integer.parseInt(txtCantidad_Canales.getText().trim());
		                nuevo = new Cable(id, nombre, precioBase, canales);
		            } else if (tipo.equals("Internet")) {
		                int subida = Integer.parseInt(txtVelocidad_Subida.getText().trim());
		                int bajada = Integer.parseInt(txtVelocidad_Bajada.getText().trim());
		                String tipoInternet = (String) comboBox_Tipo_Internet.getSelectedItem();
		                nuevo = new Internet(id, nombre, precioBase, subida, bajada, tipoInternet);
		            } else {
		                String numero = txtNumTelefonico.getText().trim();
		                if (numero.isEmpty()) {
		                    JOptionPane.showMessageDialog(null, "Escribe el n\u00famero telef\u00f3nico");
		                    return;
		                }
		                int minutos = Integer.parseInt(txtCantMinutos.getText().trim());
		                nuevo = new Telefono(id, nombre, precioBase, numero, minutos);
		            }

		            if (!Movistar.getInstance().registrarServicio(nuevo)) {
		                JOptionPane.showMessageDialog(null, "No se pudo registrar el servicio");
		                return;
		            }
		            Movistar.getInstance().guardarDatos();
		            loadServicios();
		            limpiarFormulario();
		            JOptionPane.showMessageDialog(null, "Servicio registrado");
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null,
		                    "Revisa que el precio, los canales, las velocidades y los minutos sean n\u00fameros");
		        }
			}
		});
		btnRegistrar.setBounds(403, 365, 159, 45);
		contentPanel.add(btnRegistrar);
	
		CardLayout Cambiante = new CardLayout();
		panelCambiante = new JPanel(Cambiante);
		
		panelCambiante_1 = new JPanel();
		panelCambiante_1.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelCambiante_1.setBounds(10, 199, 547, 88);
		contentPanel.add(panelCambiante_1);
		panelCambiante_1.setLayout(new CardLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.window);
		panel.setLayout(null);
		panelCambiante_1.add(panel, "<<Seleccione>>");
		
		JPanel panel_Telefonico = new JPanel();
		panel_Telefonico.setBackground(SystemColor.window);
		panelCambiante_1.add(panel_Telefonico, "Teléfono");
		panel_Telefonico.setLayout(null);
		
		JLabel label_4 = new JLabel("Numero Tel\u00E9fonico:");
		label_4.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_4.setBounds(12, 13, 148, 16);
		panel_Telefonico.add(label_4);
		
		txtNumTelefonico = new JTextField();
		txtNumTelefonico.setColumns(10);
		txtNumTelefonico.setBounds(12, 40, 241, 30);
		panel_Telefonico.add(txtNumTelefonico);
		
		txtCantMinutos = new JTextField();
		txtCantMinutos.setColumns(10);
		txtCantMinutos.setBounds(285, 40, 241, 30);
		panel_Telefonico.add(txtCantMinutos);
		
		JLabel label_5 = new JLabel("Cantidad de Minutos:");
		label_5.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_5.setBounds(275, 13, 165, 16);
		panel_Telefonico.add(label_5);
		
		JPanel panel_Internet = new JPanel();
		panel_Internet.setBackground(SystemColor.window);
		panelCambiante_1.add(panel_Internet, "Internet");
		panel_Internet.setLayout(null);
		
		JLabel label_1 = new JLabel("Velocidad de Subida:");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_1.setBounds(12, 16, 134, 16);
		panel_Internet.add(label_1);
		
		txtVelocidad_Subida = new JTextField();
		txtVelocidad_Subida.setColumns(10);
		txtVelocidad_Subida.setBounds(153, 13, 112, 22);
		panel_Internet.add(txtVelocidad_Subida);
		
		JLabel label_2 = new JLabel("Velocidad de Bajada:");
		label_2.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_2.setBounds(277, 16, 144, 16);
		panel_Internet.add(label_2);
		
		txtVelocidad_Bajada = new JTextField();
		txtVelocidad_Bajada.setColumns(10);
		txtVelocidad_Bajada.setBounds(419, 13, 116, 22);
		panel_Internet.add(txtVelocidad_Bajada);
		
		comboBox_Tipo_Internet = new JComboBox();
		comboBox_Tipo_Internet.setModel(new DefaultComboBoxModel(new String[] {"Fibra", "Cobre"}));
		comboBox_Tipo_Internet.setBounds(153, 52, 112, 22);
		panel_Internet.add(comboBox_Tipo_Internet);
		
		JLabel label_3 = new JLabel("Tipo de Internet:");
		label_3.setFont(new Font("Tahoma", Font.BOLD, 13));
		label_3.setBounds(12, 55, 112, 16);
		panel_Internet.add(label_3);
		
		JPanel panel_Cable = new JPanel();
		panel_Cable.setBackground(SystemColor.window);
		panelCambiante_1.add(panel_Cable, "Cable");
		panel_Cable.setLayout(null);
		
		JLabel label = new JLabel("Cantidad de Canales:");
		label.setFont(new Font("Tahoma", Font.BOLD, 13));
		label.setBounds(12, 13, 138, 16);
		panel_Cable.add(label);
		
		txtCantidad_Canales = new JTextField();
		txtCantidad_Canales.setColumns(10);
		txtCantidad_Canales.setBounds(12, 42, 519, 28);
		panel_Cable.add(txtCantidad_Canales);
		
		loadServicios();
		txtID_Servicio.setText(String.valueOf(siguienteId()));
		
		JPanel panelTitulo = new JPanel();
		panelTitulo.setBackground(SystemColor.textHighlight);
		panelTitulo.setBounds(0, 0, 574, 68);
		contentPanel.add(panelTitulo);
		panelTitulo.setLayout(null);
		
		if (servicio != null) {
			modifLoadServicio(servicio);
			btnRegistrar.setText("Modificar Servicio");
			comboBox_Tipo.setEnabled(false);
		}
		
		JLabel lblNewLabel = new JLabel("Gesti\u00F3n de Servicios");
		lblNewLabel.setForeground(SystemColor.textHighlightText);
		lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblNewLabel.setBounds(12, 13, 241, 42);
		panelTitulo.add(lblNewLabel);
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
	
	private void modifLoadServicio(Servicio s) {
		txtID_Servicio.setText(String.valueOf(s.getId()));
		txtNombreServicio.setText(s.getNombre());
		txtPrecio.setText(String.valueOf(s.getPrecioIndividual()));
		if (s instanceof Cable) {
			Cable c = (Cable) s;
			comboBox_Tipo.setSelectedItem("Cable");
			txtCantidad_Canales.setText(String.valueOf(c.getCantCanales()));
		} else if (s instanceof Internet) {
			Internet i = (Internet) s;
			comboBox_Tipo.setSelectedItem("Internet");
			txtVelocidad_Subida.setText(String.valueOf(i.getVelocidadSubida()));
			txtVelocidad_Bajada.setText(String.valueOf(i.getVelocidadBajada()));
			comboBox_Tipo_Internet.setSelectedItem(i.getTipo());
		} else {
			Telefono t = (Telefono) s;
			comboBox_Tipo.setSelectedItem("Teléfono");
			txtNumTelefonico.setText(t.getNumTelefono());
			txtCantMinutos.setText(String.valueOf(t.getCantMinutos()));
		}
	}
	
	private int siguienteId() {
	    int max = 0;
	    for (Servicio s : Movistar.getInstance().listarServicios()) {
	        if (s.getId() > max) {
	            max = s.getId();
	        }
	    }
	    return max + 1;
	}

	private void limpiarFormulario() {
	    txtNombreServicio.setText("");
	    txtPrecio.setText("");
	    txtCantidad_Canales.setText("");
	    txtVelocidad_Subida.setText("");
	    txtVelocidad_Bajada.setText("");
	    txtNumTelefonico.setText("");
	    txtCantMinutos.setText("");
	    comboBox_Tipo.setSelectedIndex(0);
	    txtID_Servicio.setText(String.valueOf(siguienteId()));
	}
}
