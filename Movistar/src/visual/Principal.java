package visual;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Administrativo;
import logico.Cliente;
import logico.Comercial;
import logico.Factura;
import logico.Movistar;
import logico.Personal;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;

import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;
import javax.swing.border.TitledBorder;
import javax.swing.UIManager;

public class Principal extends JFrame {

	private final JPanel contentPanel = new JPanel();
	private JPanel contentPane;
	private Dimension dim;
	private JPopupMenu popupMenu;
	private JPopupMenu popupMenu_Plan_Servicio;
	/**
	 * Create the dialog.
	 */
	public Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				Movistar.getInstance().guardarDatos();
			}
		});
		setTitle("Pantalla Principal - Movistar");
		setBounds(100, 100, 1034, 618);
		
		dim = getToolkit().getScreenSize(); //tomar el ancho de la pantalla
		//setSize(dim.width, dim.height-30);  //asignarle el tama;o
		setLocationRelativeTo(null);
		
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JButton btnGestionPersonal = new JButton("Gesti\u00F3n de Personal");
		btnGestionPersonal.setBackground(SystemColor.textHighlight);
		btnGestionPersonal.setForeground(Color.WHITE);
		btnGestionPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				popupMenu.show(btnGestionPersonal, 0, btnGestionPersonal.getHeight());
			}
		});
		btnGestionPersonal.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnGestionPersonal.setBounds(68, 189, 157, 32);
		contentPanel.add(btnGestionPersonal);
		
		popupMenu = new JPopupMenu();
		addPopup(btnGestionPersonal, popupMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Registrar Personal");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				RegistroDePersonal registroPersonal = new RegistroDePersonal();
				registroPersonal.setLocationRelativeTo(null); 
				registroPersonal.setVisible(true);
			}
		});
		popupMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Lista de Personal");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ListarPersonal tabla = new ListarPersonal();
				tabla.setLocationRelativeTo(null); 
				tabla.setVisible(true);
			}
		});
		popupMenu.add(mntmNewMenuItem_1);
		
		
		JPopupMenu popupMenu_1 = new JPopupMenu();
		JButton btnControlDeClientes = new JButton("Control de Clientes");
		btnControlDeClientes.setBackground(SystemColor.textHighlight);
		btnControlDeClientes.setForeground(Color.WHITE);
		addPopup(btnControlDeClientes, popupMenu_1);
		btnControlDeClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenu_1.show(btnControlDeClientes, 0, btnControlDeClientes.getHeight());
			}
		});
		btnControlDeClientes.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnControlDeClientes.setBounds(68, 234, 157, 32);
		contentPanel.add(btnControlDeClientes);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Registrar Cliente");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegistroCliente dialog = new RegistroCliente();
				dialog.setLocationRelativeTo(null);
				dialog.setModal(true);
				dialog.setVisible(true);
			}
		});
		popupMenu_1.add(mntmNewMenuItem_4);
		
		JMenuItem mntmNewMenuItem_5 = new JMenuItem("Gesti\u00F3n de Clientes");
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Movistar.getInstance().getLosClientes().isEmpty()) {
					javax.swing.JOptionPane.showMessageDialog(
							null,
							"No hay clientes registrados.",
							"Aviso",
							javax.swing.JOptionPane.INFORMATION_MESSAGE
						);
						return;
				}
				GestionCliente dialogCliente = new GestionCliente();
				dialogCliente.setLocationRelativeTo(null);
				dialogCliente.setModal(true);
				dialogCliente.setVisible(true);
			}
		});
		popupMenu_1.add(mntmNewMenuItem_5);
		
		popupMenu_Plan_Servicio = new JPopupMenu();
		
		JButton btnPlanesYServicios = new JButton("Planes y Servicios");
		btnPlanesYServicios.setForeground(Color.WHITE);
		btnPlanesYServicios.setBackground(SystemColor.textHighlight);
		btnPlanesYServicios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenu_Plan_Servicio.show(btnPlanesYServicios, 0, btnPlanesYServicios.getHeight());
			}
		});
		btnPlanesYServicios.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnPlanesYServicios.setBounds(68, 279, 157, 31);
		contentPanel.add(btnPlanesYServicios);
		
		
		addPopup(btnPlanesYServicios, popupMenu_Plan_Servicio);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Gesti\u00F3n de Planes");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GestionDePlanes planes = new GestionDePlanes(null);
				planes.setLocationRelativeTo(null); 
				planes.setVisible(true);
			}
		});
		
		JMenu mnNewMenu = new JMenu("Gesti\u00F3n de Servicios");
		popupMenu_Plan_Servicio.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Registrar Servicios");
		if(Movistar.getUsuarioActual() != null && Movistar.getUsuarioActual() instanceof Comercial) {
			mntmNewMenuItem_2.setVisible(false);
		}
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GestionDeServicios servicios = new GestionDeServicios(null);
				servicios.setLocationRelativeTo(null); 
				servicios.setVisible(true);
			}
		});
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenuItem mntmNewMenuItem_6 = new JMenuItem("Listado de Servicios");
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListServicios listado = new ListServicios();
				listado.setLocationRelativeTo(null); 
				listado.setVisible(true);
			}
		});
		mnNewMenu.add(mntmNewMenuItem_6);
		popupMenu_Plan_Servicio.add(mntmNewMenuItem_3);
		
		JButton btnFacturacin = new JButton("Facturaci\u00F3n");
		btnFacturacin.setForeground(Color.WHITE);
		btnFacturacin.setBackground(SystemColor.textHighlight);

		btnFacturacin.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnFacturacin.setBounds(68, 323, 157, 32);
		contentPanel.add(btnFacturacin);

		JPopupMenu popupMenuFacturas = new JPopupMenu();
		addPopup(btnFacturacin, popupMenuFacturas);

		JMenuItem itemFacturasLista = new JMenuItem("Listar Facturas");
		itemFacturasLista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (Movistar.getInstance().getLasFacturas().isEmpty()) {
					javax.swing.JOptionPane.showMessageDialog(
						null,
						"No hay facturas registradas.",
						"Aviso",
						javax.swing.JOptionPane.INFORMATION_MESSAGE
					);
					return;
				}
				ListarFacturas listar = new ListarFacturas();
				listar.setLocationRelativeTo(null);
				listar.setVisible(true);
			}
		});
		
		JMenu menuGenerarFacturas = new JMenu("Generar Facturas");
				
		JMenuItem itemGenerarMes = new JMenuItem("Generar Facturas del Mes");
		itemGenerarMes.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
					int opcion = javax.swing.JOptionPane.showConfirmDialog(
							Principal.this,
							"Se generar\u00e1n las facturas faltantes del mes actual.\n\n"
							+ "Aviso: Esta acci\u00f3n puede desactivar contratos.\n\n\n"
							+ "\u00bfDesea continuar?",
							"Confirmar",
							javax.swing.JOptionPane.YES_NO_OPTION
						);

						if (opcion == javax.swing.JOptionPane.YES_OPTION) {
							int idVendedor = Movistar.getUsuarioActual().getId();
							int generadas = 0;
							for (Cliente c : Movistar.getInstance().getLosClientes()) {
								if (Movistar.getInstance().generarFactura(c.getId(), idVendedor) != null) {
									generadas++;
								}
							}
							if (generadas == 0) {
								javax.swing.JOptionPane.showMessageDialog(
									Principal.this,
									"No hay facturas pendientes por generar para el mes actual.",
									"Facturaci\u00f3n",
									javax.swing.JOptionPane.INFORMATION_MESSAGE
								);
							} else {
								Movistar.getInstance().guardarDatos();
								javax.swing.JOptionPane.showMessageDialog(
									Principal.this,
									"Proceso completado. Facturas generadas: " + generadas,
									"Facturaci\u00f3n",
									javax.swing.JOptionPane.INFORMATION_MESSAGE
								);
							}
						}
						}
				});
						
		JMenuItem itemGenerarSeleccion = new JMenuItem("Generar Seleccion");
		itemGenerarSeleccion.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (!Movistar.getInstance().hayClientesPendientesFacturacion()) {
						javax.swing.JOptionPane.showMessageDialog(
							Principal.this,
							"No hay clientes pendientes por facturar en el mes actual.",
							"Facturaci\u00f3n",
							javax.swing.JOptionPane.INFORMATION_MESSAGE
						);
						return;
					}

						GenerarSeleccionFacturas ventana = new GenerarSeleccionFacturas();
						ventana.setLocationRelativeTo(null);
						ventana.setVisible(true);
						}
				});
								
		menuGenerarFacturas.add(itemGenerarMes);
		menuGenerarFacturas.add(itemGenerarSeleccion);
		popupMenuFacturas.add(menuGenerarFacturas);
		popupMenuFacturas.add(itemFacturasLista);

		btnFacturacin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenuFacturas.show(btnFacturacin, 0, btnFacturacin.getHeight());
			}
		});
		
		JButton btnConsultas = new JButton("Consultas");
		btnConsultas.setForeground(Color.WHITE);
		btnConsultas.setBackground(SystemColor.textHighlight);
		btnConsultas.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnConsultas.setBounds(68, 362, 157, 31);
		contentPanel.add(btnConsultas);
		JPopupMenu popupConsultas = new JPopupMenu();
		if(Movistar.getClienteActual() != null) {
		addPopup(btnConsultas, popupConsultas);
		
		JMenuItem itemMisFacturas = new JMenuItem("Mis Facturas");
		popupConsultas.add(itemMisFacturas);
		itemMisFacturas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int tiene = 0;
				for(Factura f: Movistar.getInstance().getLasFacturas()) {
					if(f.getCliente() == Movistar.getClienteActual()) {
						tiene++;
					}
				}
				if(tiene == 0) {
					javax.swing.JOptionPane.showMessageDialog(
							Principal.this,
							"Usted no tiene facturas.",
							"Aviso",
							javax.swing.JOptionPane.INFORMATION_MESSAGE
						);
					return;
				}
				ListarFacturas tabla = new ListarFacturas();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		JMenuItem itemMisPlanes = new JMenuItem("Mis Planes");
		popupConsultas.add(itemMisPlanes);
		itemMisPlanes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Movistar.getClienteActual().getPlanesContratados().isEmpty()) {
					javax.swing.JOptionPane.showMessageDialog(
						Principal.this,
						"Usted no tiene planes registrados.",
						"Aviso",
						javax.swing.JOptionPane.INFORMATION_MESSAGE
					);
					return;
				}
				MisPlanes tabla = new MisPlanes();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		
		JMenuItem itemMiDeuda = new JMenuItem("Mi Deuda");
		popupConsultas.add(itemMiDeuda);
		itemMiDeuda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int debe = Movistar.getInstance().contarFacturasPendientes(Movistar.getClienteActual().getId());
				if(debe == 0) {
					javax.swing.JOptionPane.showMessageDialog(
						Principal.this,
						"Usted no debe ninguna factura.",
						"Deuda",
						javax.swing.JOptionPane.INFORMATION_MESSAGE
					);
					return;
				}
				DeudaFacturas tabla = new DeudaFacturas();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		}else {
			JMenuItem itemConsultaPersonal = new JMenuItem("Consultar Cliente");
			popupConsultas.add(itemConsultaPersonal);
			itemConsultaPersonal.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if(Movistar.getInstance().getLosClientes().isEmpty()) {
						javax.swing.JOptionPane.showMessageDialog(
								Principal.this,
								"No hay clientes registrados.",
								"Aviso",
								javax.swing.JOptionPane.INFORMATION_MESSAGE
							);
						return;
					}
					ListarClientes tabla = new ListarClientes();
					tabla.setLocationRelativeTo(null);
					tabla.setVisible(true);
				}
			});

		}
		btnConsultas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupConsultas.show(btnConsultas, 0, btnConsultas.getHeight());
			}
		});
		JButton btnReportes = new JButton("Reportes");
		btnReportes.setBackground(SystemColor.textHighlight);
		btnReportes.setForeground(Color.WHITE);
		btnReportes.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnReportes.setBounds(68, 400, 157, 32);
		contentPanel.add(btnReportes);
		
		JPopupMenu popupReportes = new JPopupMenu();
		addPopup(btnReportes, popupReportes);
		btnReportes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupReportes.show(btnReportes, 0, btnReportes.getHeight());
			}
		});
		
		JMenuItem itemSucursalVentas = new JMenuItem("Facturas Sucursal");
		itemSucursalVentas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReporteSucursalVentas tabla = new ReporteSucursalVentas();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		popupReportes.add(itemSucursalVentas);
		
		JMenuItem itemPersonalVentas = new JMenuItem("Facturas por Personal");
		itemPersonalVentas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReportesVentasPersonal tabla = new ReportesVentasPersonal();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		popupReportes.add(itemPersonalVentas);
		
		JMenuItem itemPlanesContratados = new JMenuItem("Planes Contratados");
		itemPlanesContratados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReportesPlanesContratados tabla = new ReportesPlanesContratados();
				tabla.setLocationRelativeTo(null);
				tabla.setVisible(true);
			}
		});
		popupReportes.add(itemPlanesContratados);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBackground(SystemColor.inactiveCaptionBorder);
		lblNewLabel_2.setIcon(new ImageIcon(Principal.class.getResource("/images/ImagendederechaBlanco.png")));
		lblNewLabel_2.setBounds(359, 189, 600, 330);
		contentPanel.add(lblNewLabel_2);
		
		JButton btnRespaldar = new JButton("Respaldar Datos");
		btnRespaldar.setForeground(SystemColor.window);
		btnRespaldar.setBackground(SystemColor.textHighlight);
		btnRespaldar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Movistar.getInstance().guardarDatos();

				Thread hiloEnvio = new Thread(new Runnable() {
					public void run() {
						Socket sfd = null;
						DataOutputStream salidaSocket = null;
						FileInputStream lector = null;

						try {
							File archivoLocal = new File("movistar.dat");
							lector = new FileInputStream(archivoLocal);

							sfd = new Socket("127.0.0.1", 7000);
							salidaSocket = new DataOutputStream(new BufferedOutputStream(sfd.getOutputStream()));

							int unByte;
							while ((unByte = lector.read()) != -1) {
								salidaSocket.write(unByte);
							}

							salidaSocket.flush();
							lector.close();
							salidaSocket.close();
							sfd.close();

							SwingUtilities.invokeLater(new Runnable() {
								public void run() {
									JOptionPane.showMessageDialog(null, "Respaldo enviado con éxito", "Respaldo", JOptionPane.INFORMATION_MESSAGE);
								}
							});
						} catch (UnknownHostException uhe) {
							System.out.println("No se puede acceder al servidor.");
						} catch (IOException ioe) {
							SwingUtilities.invokeLater(new Runnable() {
								public void run() {
									JOptionPane.showMessageDialog(null, "No se pudo conectar con el servidor de respaldo", "Error de red", JOptionPane.ERROR_MESSAGE);
								}
							});
						}
					}
				});
				hiloEnvio.start();
			}
		});
		if(Movistar.getClienteActual() != null || Movistar.getUsuarioActual() instanceof Comercial) {
			btnRespaldar.setVisible(false);
		}
		btnRespaldar.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnRespaldar.setBounds(68, 504, 157, 32);
		contentPanel.add(btnRespaldar);
		
		JButton btnSesion = new JButton("Sesi\u00F3n");
		btnSesion.setForeground(SystemColor.textHighlight);
		btnSesion.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnSesion.setBackground(SystemColor.window);
		btnSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SesionActual ventanaLogin = new SesionActual();
				ventanaLogin.setLocationRelativeTo(null);
				ventanaLogin.setVisible(true);
			}
		});
		btnSesion.setBounds(907, 88, 97, 32);
		contentPanel.add(btnSesion);
		
		JLabel lblNewLabel_3 = new JLabel("Bienvenido al Sistema");
		lblNewLabel_3.setFont(new Font("Microsoft JhengHei UI", Font.BOLD, 20));
		lblNewLabel_3.setBounds(358, 99, 339, 52);
		contentPanel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Plataforma de Gesti\u00F3n y administraci\u00F3n de Movistar");
		lblNewLabel_4.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(359, 144, 390, 32);
		contentPanel.add(lblNewLabel_4);
		
		JLabel lblConectando = new JLabel("Conectando personas, servicios y soluciones.");
		lblConectando.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 15));
		lblConectando.setBounds(498, 526, 390, 32);
		contentPanel.add(lblConectando);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel.setBackground(SystemColor.inactiveCaptionBorder);
		panel.setBounds(0, 0, 1016, 84);
		contentPanel.add(panel);
		panel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("Movistar");
			lblNewLabel.setBounds(91, 13, 246, 58);
			panel.add(lblNewLabel);
			lblNewLabel.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 40));
		}
		{
			JLabel lblNewLabel_1 = new JLabel("");
			lblNewLabel_1.setBounds(12, 0, 80, 84);
			panel.add(lblNewLabel_1);
			lblNewLabel_1.setIcon(new ImageIcon(Principal.class.getResource("/images/logomini.png")));
		}
		
		
		
		Cliente cli = Movistar.getClienteActual();
		Personal emp = Movistar.getUsuarioActual();
		if(emp != null) {
			if(emp instanceof Comercial) {
				btnGestionPersonal.setEnabled(false);
				btnReportes.setEnabled(false);
				
			}
		}else if(cli != null) {
			btnGestionPersonal.setEnabled(false);
			btnReportes.setEnabled(false);
			btnControlDeClientes.setEnabled(false);
			btnPlanesYServicios.setEnabled(false);
			btnFacturacin.setEnabled(false);
		}
	}
	
	private static void addPopup(Component component, final JPopupMenu popup) {
	}
}
