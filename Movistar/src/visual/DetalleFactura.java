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
		setBounds(100, 100, 522, 601);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

		JScrollPane scrollPane = new JScrollPane();

		JLabel lblNewLabel = new JLabel("Planes Incluidos");
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		JLabel lblNewLabel_1 = new JLabel("Datos Generales");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JLabel lblDatosDelCliente = new JLabel("Datos del Cliente");
		lblDatosDelCliente.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		JLabel lblNombre_1 = new JLabel("Nombre");
		JLabel lblCedula = new JLabel("C\u00e9dula");

		textNombreC = new JTextField();
		textNombreC.setEditable(false);
		textNombreC.setColumns(10);

		textCedulaC = new JTextField();
		textCedulaC.setEditable(false);
		textCedulaC.setColumns(10);

		textTelefonoC = new JTextField();
		textTelefonoC.setEditable(false);
		textTelefonoC.setColumns(10);

		JLabel lblTelefono_1 = new JLabel("Tel\u00e9fono");
		JLabel lblDeudaTotal = new JLabel("Estado");

		textEstadoC = new JTextField();
		textEstadoC.setEditable(false);
		textEstadoC.setColumns(10);

		GroupLayout gl_panel_1 = new GroupLayout(panel_1);
		gl_panel_1.setHorizontalGroup(
			gl_panel_1.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(lblNombre_1, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
							.addGap(53)
							.addComponent(lblCedula, GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
							.addContainerGap(65, Short.MAX_VALUE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
								.addComponent(textNombreC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblTelefono_1, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel_1.createParallelGroup(Alignment.LEADING)
								.addComponent(lblDeudaTotal, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
								.addComponent(textCedulaC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addContainerGap(22, Short.MAX_VALUE))
						.addGroup(gl_panel_1.createSequentialGroup()
							.addComponent(textTelefonoC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textEstadoC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(22, Short.MAX_VALUE))))
		);
		gl_panel_1.setVerticalGroup(
			gl_panel_1.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel_1.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNombre_1)
						.addComponent(lblCedula))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(textNombreC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textCedulaC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTelefono_1)
						.addComponent(lblDeudaTotal))
					.addGap(4)
					.addGroup(gl_panel_1.createParallelGroup(Alignment.BASELINE)
						.addComponent(textEstadoC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textTelefonoC, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(49, Short.MAX_VALUE))
		);
		panel_1.setLayout(gl_panel_1);

		tableContratados = new JTable(modeloContratados);
		scrollPane.setViewportView(tableContratados);

		JLabel lblNombre = new JLabel("ID");
		textIdFact = new JTextField();
		textIdFact.setEditable(false);
		textIdFact.setColumns(10);

		JLabel lblApellido = new JLabel("Estado");
		textEstado = new JTextField();
		textEstado.setEditable(false);
		textEstado.setColumns(10);

		JLabel lblCdula = new JLabel("Sucursal");
		textSucu = new JTextField();
		textSucu.setEditable(false);
		textSucu.setColumns(10);

		JLabel lblTelefono = new JLabel("Vendedor");
		textVendedor = new JTextField();
		textVendedor.setEditable(false);
		textVendedor.setColumns(10);

		JLabel lblFechaDeEmision = new JLabel("Fecha de Emisi\u00f3n");
		textFechaEmision = new JTextField();
		textFechaEmision.setEditable(false);
		textFechaEmision.setColumns(10);

		lblFechaDeCorte = new JLabel("Fecha de Corte");
		textFechaCorteP = new JTextField();
		textFechaCorteP.setEditable(false);
		textFechaCorteP.setColumns(10);

		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(lblNombre, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
							.addGap(53)
							.addComponent(lblApellido, GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
							.addContainerGap(65, Short.MAX_VALUE))
						.addGroup(gl_panel.createSequentialGroup()
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(textIdFact, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblCdula, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(lblTelefono, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
								.addComponent(textEstado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
							.addContainerGap(22, Short.MAX_VALUE))
						.addGroup(gl_panel.createSequentialGroup()
							.addGroup(gl_panel.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(lblFechaDeEmision, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(textSucu, Alignment.LEADING))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
								.addComponent(textVendedor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblFechaDeCorte, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE))
							.addContainerGap(22, Short.MAX_VALUE))
						.addGroup(gl_panel.createSequentialGroup()
							.addComponent(textFechaEmision, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(textFechaCorteP, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE)
							.addContainerGap(22, Short.MAX_VALUE))))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNombre)
						.addComponent(lblApellido))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textIdFact, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textEstado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblCdula)
						.addComponent(lblTelefono))
					.addGap(4)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textVendedor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textSucu, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblFechaDeEmision)
						.addComponent(lblFechaDeCorte))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textFechaEmision, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(textFechaCorteP, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(17, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);

		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addComponent(contentPanel, GroupLayout.PREFERRED_SIZE, 537, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(contentPanel, GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE))
		);

		JLabel lblMontoTotal = new JLabel("Monto Total");
		lblMontoTotal.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		textMonto = new JTextField();
		textMonto.setEditable(false);
		textMonto.setColumns(10);

		JButton btnNewButton = new JButton("Cerrar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		btnPagarFactura = new JButton("Pagar Factura");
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
		
		JLabel lblTotal = new JLabel("Subtotal");
		lblTotal.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblItbis = new JLabel("ITBIS");
		lblItbis.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		textItbis = new JTextField();
		textItbis.setText("0.0");
		textItbis.setEditable(false);
		textItbis.setColumns(10);
		
		textTotal = new JTextField();
		textTotal.setText("0.0");
		textTotal.setEditable(false);
		textTotal.setColumns(10);

		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
									.addComponent(lblDatosDelCliente, GroupLayout.PREFERRED_SIZE, 155, GroupLayout.PREFERRED_SIZE)
									.addGroup(gl_contentPanel.createParallelGroup(Alignment.TRAILING, false)
										.addComponent(panel_1, Alignment.LEADING, 0, 0, Short.MAX_VALUE)
										.addComponent(panel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 292, Short.MAX_VALUE)
										.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
											.addComponent(lblItbis, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
											.addComponent(lblTotal)))
									.addComponent(lblNewLabel_1, GroupLayout.PREFERRED_SIZE, 155, GroupLayout.PREFERRED_SIZE))
								.addComponent(lblMontoTotal, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE))
							.addPreferredGap(ComponentPlacement.RELATED)
							.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPanel.createSequentialGroup()
									.addComponent(textTotal, GroupLayout.PREFERRED_SIZE, 195, GroupLayout.PREFERRED_SIZE)
									.addContainerGap())
								.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
									.addGroup(gl_contentPanel.createSequentialGroup()
										.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
											.addComponent(lblNewLabel)
											.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
											.addComponent(textMonto, 195, 195, 195))
										.addContainerGap(25, Short.MAX_VALUE))
									.addGroup(gl_contentPanel.createSequentialGroup()
										.addComponent(textItbis, GroupLayout.PREFERRED_SIZE, 195, GroupLayout.PREFERRED_SIZE)
										.addContainerGap()))))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addComponent(btnPagarFactura)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(btnNewButton)
							.addGap(23))))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addGap(6)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel_1)
						.addComponent(lblNewLabel))
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING, false)
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addGap(6)
							.addComponent(panel, GroupLayout.PREFERRED_SIZE, 199, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(lblDatosDelCliente)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(panel_1, GroupLayout.PREFERRED_SIZE, 144, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPanel.createSequentialGroup()
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(scrollPane, 0, 0, Short.MAX_VALUE)))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTotal, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE)
						.addComponent(textTotal, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(8)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblItbis, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE)
						.addComponent(textItbis, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(textMonto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblMontoTotal, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_contentPanel.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnPagarFactura)
						.addComponent(btnNewButton)))
		);
		contentPanel.setLayout(gl_contentPanel);
		getContentPane().setLayout(groupLayout);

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