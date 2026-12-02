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
		{
			JLabel lblNewLabel = new JLabel("Movistar");
			lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 40));
			lblNewLabel.setBounds(411, 49, 246, 65);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblNewLabel_1 = new JLabel("New label");
			lblNewLabel_1.setIcon(new ImageIcon(Principal.class.getResource("/images/logomovistarmini.png")));
			lblNewLabel_1.setBounds(235, 22, 152, 138);
			contentPanel.add(lblNewLabel_1);
		}
		
		JButton btnGestionPersonal = new JButton("Gesti\u00F3n de Personal");
		btnGestionPersonal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				popupMenu.show(btnGestionPersonal, 0, btnGestionPersonal.getHeight());
			}
		});
		btnGestionPersonal.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnGestionPersonal.setBounds(68, 217, 157, 23);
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
		addPopup(btnControlDeClientes, popupMenu_1);
		btnControlDeClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenu_1.show(btnControlDeClientes, 0, btnControlDeClientes.getHeight());
			}
		});
		btnControlDeClientes.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnControlDeClientes.setBounds(68, 251, 157, 23);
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
		btnPlanesYServicios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenu_Plan_Servicio.show(btnPlanesYServicios, 0, btnPlanesYServicios.getHeight());
			}
		});
		btnPlanesYServicios.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnPlanesYServicios.setBounds(68, 289, 157, 23);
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

		btnFacturacin.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnFacturacin.setBounds(68, 323, 157, 23);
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
		btnConsultas.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnConsultas.setBounds(68, 357, 157, 23);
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
		btnReportes.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnReportes.setBounds(68, 391, 157, 23);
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
		lblNewLabel_2.setIcon(new ImageIcon(Principal.class.getResource("/images/imagenderecha.png")));
		lblNewLabel_2.setBounds(364, 132, 612, 404);
		contentPanel.add(lblNewLabel_2);
		
		JButton btnNewButton_2 = new JButton("Sesi\u00F3n");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				SesionActual ventanaLogin = new SesionActual();
				ventanaLogin.setLocationRelativeTo(null);
				ventanaLogin.setVisible(true);
			}
		}); 
		btnNewButton_2.setBounds(866, 79, 127, 23);
		contentPanel.add(btnNewButton_2);
		
		JLabel lblNewLabel_3 = new JLabel("New label");
		lblNewLabel_3.setIcon(new ImageIcon(Principal.class.getResource("/images/useridk.png")));
		lblNewLabel_3.setBounds(838, 68, 37, 43);
		contentPanel.add(lblNewLabel_3);
		
		JButton btnRespaldar = new JButton("Respaldar Datos");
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
		btnRespaldar.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnRespaldar.setBounds(68, 513, 157, 23);
		contentPanel.add(btnRespaldar);
		
		
		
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
