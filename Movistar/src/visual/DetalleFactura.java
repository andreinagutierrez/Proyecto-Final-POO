package visual;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Cliente;
import logico.Factura;
import logico.Movistar;
import logico.Plan;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;

public class DetalleFactura extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private Factura factura;
	private JTextField textIdFact;
	private JTextField textEstado;
	private JTextField textSucu;
	private JTextField textVendedor;
	private JTable tableContratados;
	private DefaultTableModel modeloContratados;
	private ArrayList<Plan> contratadosVista = new ArrayList<>();
	private JTextField textNombreC;
	private JTextField textCedulaC;
	private JTextField textTelefonoC;
	private JTextField textEstadoC;
	private JTextField textFechaEmision;
	private JTextField textFechaCorteP;
	private JTextField textMonto;
	private JLabel lblFechaDeCorte;
	private JButton btnPagarFactura;
	private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	private JTextField textItbis;
	private JTextField textTotal;

	public DetalleFactura(java.awt.Window owner, Factura factura) {
		super(owner);
		setModal(true);
		setLocationRelativeTo(owner);
		this.factura = factura;

		modeloContratados = new DefaultTableModel() {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloContratados.addColumn("ID");
		modeloContratados.addColumn("Nombre");
		modeloContratados.addColumn("Precio");

		setTitle("Detalle Factura");
		setBounds(100, 100, 597, 707);
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBounds(0, 0, 582, 677);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(330, 120, 228, 388);

		JLabel lblNewLabel = new JLabel("Planes Incluidos");
		lblNewLabel.setBounds(327, 86, 115, 19);
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.window);
		panel.setBounds(17, 112, 295, 199);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		JLabel lblNewLabel_1 = new JLabel("Datos Generales");
		lblNewLabel_1.setBounds(17, 87, 155, 19);
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JLabel lblDatosDelCliente = new JLabel("Datos del Cliente");
		lblDatosDelCliente.setBounds(17, 332, 155, 19);
		lblDatosDelCliente.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.window);
		panel_1.setBounds(17, 364, 295, 144);
		panel_1.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		JLabel lblNombre_1 = new JLabel("Nombre");
		lblNombre_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNombre_1.setBounds(14, 15, 85, 16);
		JLabel lblCedula = new JLabel("C\u00e9dula");
		lblCedula.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCedula.setBounds(152, 15, 81, 16);

		textNombreC = new JTextField();
		textNombreC.setBackground(SystemColor.window);
		textNombreC.setBounds(14, 38, 116, 22);
		textNombreC.setEditable(false);
		textNombreC.setColumns(10);

		textCedulaC = new JTextField();
		textCedulaC.setBackground(SystemColor.window);
		textCedulaC.setBounds(151, 38, 116, 22);
		textCedulaC.setEditable(false);
		textCedulaC.setColumns(10);

		textTelefonoC = new JTextField();
		textTelefonoC.setBackground(SystemColor.window);
		textTelefonoC.setBounds(14, 98, 116, 22);
		textTelefonoC.setEditable(false);
		textTelefonoC.setColumns(10);

		JLabel lblTelefono_1 = new JLabel("Tel\u00e9fono");
		lblTelefono_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTelefono_1.setBounds(14, 78, 85, 16);
		JLabel lblDeudaTotal = new JLabel("Estado");
		lblDeudaTotal.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDeudaTotal.setBounds(152, 78, 85, 16);

		textEstadoC = new JTextField();
		textEstadoC.setBackground(SystemColor.window);
		textEstadoC.setBounds(152, 98, 116, 22);
		textEstadoC.setEditable(false);
		textEstadoC.setColumns(10);

		tableContratados = new JTable(modeloContratados);
		scrollPane.setViewportView(tableContratados);

		JLabel lblNombre = new JLabel("ID");
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNombre.setBounds(14, 15, 85, 16);
		textIdFact = new JTextField();
		textIdFact.setBackground(SystemColor.textHighlightText);
		textIdFact.setBounds(14, 38, 116, 22);
		textIdFact.setEditable(false);
		textIdFact.setColumns(10);

		JLabel lblApellido = new JLabel("Estado");
		lblApellido.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblApellido.setBounds(152, 15, 81, 16);
		textEstado = new JTextField();
		textEstado.setBackground(SystemColor.textHighlightText);
		textEstado.setBounds(151, 38, 130, 22);
		textEstado.setEditable(false);
		textEstado.setColumns(10);

		JLabel lblCdula = new JLabel("Sucursal");
		lblCdula.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCdula.setBounds(14, 73, 85, 16);
		textSucu = new JTextField();
		textSucu.setBackground(SystemColor.textHighlightText);
		textSucu.setBounds(14, 98, 116, 22);
		textSucu.setEditable(false);
		textSucu.setColumns(10);

		JLabel lblTelefono = new JLabel("Vendedor");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTelefono.setBounds(152, 73, 85, 16);
		textVendedor = new JTextField();
		textVendedor.setBackground(SystemColor.textHighlightText);
		textVendedor.setBounds(152, 98, 131, 22);
		textVendedor.setEditable(false);
		textVendedor.setColumns(10);

		JLabel lblFechaDeEmision = new JLabel("Fecha de Emisi\u00f3n");
		lblFechaDeEmision.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblFechaDeEmision.setBounds(14, 133, 116, 16);
		textFechaEmision = new JTextField();
		textFechaEmision.setBackground(SystemColor.textHighlightText);
		textFechaEmision.setBounds(14, 156, 116, 22);
		textFechaEmision.setEditable(false);
		textFechaEmision.setColumns(10);

		lblFechaDeCorte = new JLabel("Fecha de Corte");
		lblFechaDeCorte.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblFechaDeCorte.setBounds(151, 133, 130, 16);
		textFechaCorteP = new JTextField();
		textFechaCorteP.setBackground(SystemColor.textHighlightText);
		textFechaCorteP.setBounds(151, 156, 130, 22);
		textFechaCorteP.setEditable(false);
		textFechaCorteP.setColumns(10);

		JLabel lblMontoTotal = new JLabel("Monto Total");
		lblMontoTotal.setBounds(355, 534, 100, 17);
		lblMontoTotal.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		textMonto = new JTextField();
		textMonto.setBackground(SystemColor.window);
		textMonto.setBounds(355, 562, 185, 22);
		textMonto.setEditable(false);
		textMonto.setColumns(10);

		JButton btnNewButton = new JButton("Cerrar");
		btnNewButton.setBackground(Color.RED);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.setForeground(SystemColor.text);
		btnNewButton.setBounds(489, 616, 81, 34);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		btnPagarFactura = new JButton("Pagar Factura");
		btnPagarFactura.setForeground(SystemColor.text);
		btnPagarFactura.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnPagarFactura.setBackground(SystemColor.textHighlight);
		btnPagarFactura.setBounds(332, 616, 145, 34);
		if(Movistar.getUsuarioActual() != null) {
			btnPagarFactura.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					pagarFacturaActual();
				}
			});
		}else {
			btnPagarFactura.setEnabled(false);
			btnPagarFactura.setVisible(false);
		}
		getContentPane().setLayout(null);
		
		JLabel lblTotal = new JLabel("Subtotal");
		lblTotal.setBounds(17, 534, 58, 17);
		lblTotal.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblItbis = new JLabel("ITBIS");
		lblItbis.setBounds(190, 534, 46, 17);
		lblItbis.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		textItbis = new JTextField();
		textItbis.setBackground(SystemColor.window);
		textItbis.setBounds(184, 562, 155, 22);
		textItbis.setText("0.0");
		textItbis.setEditable(false);
		textItbis.setColumns(10);
		
		textTotal = new JTextField();
		textTotal.setBackground(SystemColor.window);
		textTotal.setBounds(17, 562, 155, 22);
		textTotal.setText("0.0");
		textTotal.setEditable(false);
		textTotal.setColumns(10);
		contentPanel.setLayout(null);
		contentPanel.add(lblDatosDelCliente);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		panel_1.add(lblNombre_1);
		panel_1.add(lblCedula);
		panel_1.add(textNombreC);
		panel_1.add(lblTelefono_1);
		panel_1.add(lblDeudaTotal);
		panel_1.add(textCedulaC);
		panel_1.add(textTelefonoC);
		panel_1.add(textEstadoC);
		contentPanel.add(panel);
		panel.setLayout(null);
		panel.add(lblNombre);
		panel.add(lblApellido);
		panel.add(textIdFact);
		panel.add(lblCdula);
		panel.add(lblTelefono);
		panel.add(textEstado);
		panel.add(lblFechaDeEmision);
		panel.add(textSucu);
		panel.add(textVendedor);
		panel.add(lblFechaDeCorte);
		panel.add(textFechaEmision);
		panel.add(textFechaCorteP);
		contentPanel.add(lblItbis);
		contentPanel.add(lblTotal);
		contentPanel.add(lblNewLabel_1);
		contentPanel.add(lblMontoTotal);
		contentPanel.add(textTotal);
		contentPanel.add(lblNewLabel);
		contentPanel.add(scrollPane);
		contentPanel.add(textMonto);
		contentPanel.add(textItbis);
		contentPanel.add(btnPagarFactura);
		contentPanel.add(btnNewButton);
		getContentPane().add(contentPanel);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlight);
		panel_2.setBounds(0, 0, 582, 67);
		contentPanel.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Gesti\u00F3n de Factura");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblNewLabel_2.setBounds(12, 12, 202, 48);
		panel_2.add(lblNewLabel_2);

		cargarDatos(factura);
		cargarTabla(factura);
	}

	private void cargarDatos(Factura factura) {
		if (factura == null) {
			btnPagarFactura.setVisible(false);
			return;
		}

		String estado = factura.isPagada() ? "Pagada" : (factura.isVencida() ? "Vencida" : "Pendiente");
		textIdFact.setText(String.valueOf(factura.getId()));
		textEstado.setText(estado);
		textSucu.setText(factura.getSucursal() != null ? factura.getSucursal() : "");
		textVendedor.setText(factura.getVendedor() != null ? factura.getVendedor().getNombre() : "Sin vendedor");

		textFechaEmision.setText(
			factura.getFechaEmision() != null ? sdf.format(factura.getFechaEmision()) : "-"
		);

		if (factura.isPagada()) {
			lblFechaDeCorte.setText("Fecha de Pago");
			textFechaCorteP.setText(
				factura.getFechaPago() != null ? sdf.format(factura.getFechaPago()) : "-"
			);
			btnPagarFactura.setVisible(false);
		} else {
			lblFechaDeCorte.setText("Fecha de Corte");
			textFechaCorteP.setText(
				factura.getFechaCorte() != null ? sdf.format(factura.getFechaCorte()) : "-"
			);
			btnPagarFactura.setVisible(true);
		}

		Cliente cli = factura.getCliente();
		if (cli != null) {
			textNombreC.setText(cli.getNombre() != null ? cli.getNombre() : "");
			textCedulaC.setText(cli.getCedula() != null ? cli.getCedula() : "");
			textTelefonoC.setText(cli.getTelefono() != null ? cli.getTelefono() : "");
			textEstadoC.setText(cli.isContratoActivo() ? "Activo" : "Inactivo");
		} else {
			textNombreC.setText("-");
			textCedulaC.setText("-");
			textTelefonoC.setText("-");
			textEstadoC.setText("-");
		}
		textTotal.setText(String.valueOf(factura.getSubtotal()));
		textItbis.setText(String.valueOf(factura.getItbis()));
		textMonto.setText(String.valueOf(factura.getMontoTotal()));
	}

	private void pagarFacturaActual() {
		if (factura == null || factura.isPagada()) {
			return;
		}
		int opcion = JOptionPane.showConfirmDialog(
			this,
			"\u00bfConfirmar pago completo de esta factura?",
			"Confirmar pago",
			JOptionPane.YES_NO_OPTION
		);
		if (opcion == JOptionPane.YES_OPTION) {
			Movistar.getInstance().pagarFactura(factura.getId());
			Movistar.getInstance().guardarDatos();
			cargarDatos(factura);
			JOptionPane.showMessageDialog(this, "Factura pagada.");
			dispose();
		}
	}

	private void cargarTabla(Factura factura) {
		modeloContratados.setRowCount(0);
		contratadosVista.clear();

		if (factura == null || factura.getPlanesFacturados() == null) {
			return;
		}

		for (Plan p : factura.getPlanesFacturados()) {
			if (p != null) {
				contratadosVista.add(p);
				modeloContratados.addRow(new Object[] {
					p.getId(),
					p.getNombre(),
					p.calcularPrecio()
				});
			}
		}
	}
}