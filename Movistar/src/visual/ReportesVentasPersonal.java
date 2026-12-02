package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import logico.Factura;
import logico.Movistar;

public class ReportesVentasPersonal extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtDesde;
	private JTextField txtHasta;
	private JPanel panelGraficoContenedor;
	private ChartPanel chartPanel;
	private JLabel lblSinDatos;
	private final SimpleDateFormat formatoFecha = new SimpleDateFormat("dd-MM-yyyy");
	private boolean ejecutando = true;

	/**
	 * Create the dialog.
	 */
	public ReportesVentasPersonal() {
		setTitle("Reporte Facturas Personal");
		setModal(true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 672, 476);
		formatoFecha.setLenient(false);

		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		panelGraficoContenedor = new JPanel(new BorderLayout());
		lblSinDatos = new JLabel("No hay facturas.", JLabel.CENTER);
		lblSinDatos.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
				gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(panel, GroupLayout.DEFAULT_SIZE, 646, Short.MAX_VALUE)
				.addComponent(panelGraficoContenedor, GroupLayout.DEFAULT_SIZE, 646, Short.MAX_VALUE)
				);
		gl_contentPanel.setVerticalGroup(
				gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
						.addComponent(panel, GroupLayout.PREFERRED_SIZE, 53, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(panelGraficoContenedor, GroupLayout.DEFAULT_SIZE, 335, Short.MAX_VALUE))
				);

		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(ReportesVentasPersonal.class.getResource("/images/miniatura.png")));
		JLabel lblNewLabel_1 = new JLabel("Facturas por Personal");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		JLabel lblNewLabel_2 = new JLabel("Desde:");
		txtDesde = new JTextField(8);
		txtDesde.setToolTipText("DD-MM-AAAA");

		JLabel lblHasta = new JLabel("Hasta:");
		txtHasta = new JTextField(8);
		txtHasta.setToolTipText("DD-MM-AAAA");

		JButton btnFiltro = new JButton("Filtrar");
		btnFiltro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarGrafico(true);
			}
		});

		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
				gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
						.addContainerGap()
						.addComponent(lblNewLabel)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(lblNewLabel_1)
						.addGap(18)
						.addComponent(lblNewLabel_2)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(txtDesde, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(lblHasta)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(txtHasta, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
						.addComponent(btnFiltro)
						.addContainerGap())
				);
		gl_panel.setVerticalGroup(
				gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
						.addContainerGap()
						.addComponent(lblNewLabel)
						.addContainerGap(15, Short.MAX_VALUE))
				.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
						.addContainerGap(12, Short.MAX_VALUE)
						.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
								.addComponent(btnFiltro)
								.addComponent(lblNewLabel_1)
								.addComponent(lblNewLabel_2)
								.addComponent(txtDesde, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblHasta)
								.addComponent(txtHasta, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGap(10))
				);
		panel.setLayout(gl_panel);
		contentPanel.setLayout(gl_contentPanel);

		JPanel buttonPane = new JPanel();
		buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton cancelButton = new JButton("Cerrar");
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		cancelButton.setActionCommand("Cancel");
		buttonPane.add(cancelButton);

		actualizarGrafico(false);
		threadUpdate();
	}

	private void threadUpdate() {
		// TODO Auto-generated method stub
		Thread hiloGrafico = new Thread(new Runnable() {
			public void run() {
				while(ejecutando) {
					try {
						Thread.sleep(2000);
						if(ejecutando) {
							SwingUtilities.invokeLater(new Runnable(){
								public void run() {
									actualizarGrafico(false);
								}
							});
						}
					} catch (InterruptedException e) {
						ejecutando = false;
					}
				}
			}
		});
		hiloGrafico.start();
	}

	public void dispose() {
		ejecutando = false;
		super.dispose();
	}

	private void actualizarGrafico(boolean alertas) {
		Date desde = null;
		Date hasta = null;

		try {
			String strDesde = txtDesde.getText().trim();
			String strHasta = txtHasta.getText().trim();

			if (!strDesde.isEmpty()) {
				desde = formatoFecha.parse(strDesde);
			}
			if (!strHasta.isEmpty()) {
				hasta = formatoFecha.parse(strHasta);

				Calendar fin = Calendar.getInstance();
				fin.setTime(hasta);
				fin.set(Calendar.HOUR_OF_DAY, 23);
				fin.set(Calendar.MINUTE, 59);
				fin.set(Calendar.SECOND, 59);
				fin.set(Calendar.MILLISECOND, 999);
				hasta = fin.getTime();
			}
		} catch (ParseException e) {
			if(alertas) {
				JOptionPane.showMessageDialog(
						this,
						"Usa el formato DD-MM-AAAA (ej. 01-12-2026) o deja vac\u00edo sin filtro.",
						"Fecha inv\u00e1lida",
						JOptionPane.WARNING_MESSAGE
						);
			}

			return;
		}

		if (desde != null && hasta != null && desde.after(hasta)) {
			if(alertas) {
				JOptionPane.showMessageDialog(
						this,
						"La fecha 'Desde' no puede ser mayor que 'Hasta'.",
						"Rango inv\u00e1lido",
						JOptionPane.WARNING_MESSAGE
						);
			}

			return;
		}

		DefaultCategoryDataset datos = cargarDatos(desde, hasta);

		if (datos.getColumnCount() == 0) {
			chartPanel = null;
			panelGraficoContenedor.removeAll();
			panelGraficoContenedor.add(lblSinDatos, BorderLayout.CENTER);
			panelGraficoContenedor.revalidate();
			panelGraficoContenedor.repaint();
			return;
		}

		JFreeChart chart = ChartFactory.createBarChart(
				"Facturas por Personal",
				"Personal",
				"Monto",
				datos,
				PlotOrientation.VERTICAL,
				true,
				true,
				false
				);

		if (chartPanel == null) {
			chartPanel = new ChartPanel(chart);
			panelGraficoContenedor.removeAll();
			panelGraficoContenedor.add(chartPanel, BorderLayout.CENTER);
		} else {
			chartPanel.setChart(chart);
		}
		panelGraficoContenedor.revalidate();
		panelGraficoContenedor.repaint();
	}

	private DefaultCategoryDataset cargarDatos(Date desde, Date hasta) {
		DefaultCategoryDataset datos = new DefaultCategoryDataset();

		for (Factura f : Movistar.getInstance().getLasFacturas()) {
			if (!dentroDeRango(f.getFechaEmision(), desde, hasta)) {
				continue;
			}

			String vendedor = "Sin vendedor";
			if (f.getVendedor() != null) {
				String nombre = f.getVendedor().getNombre();
				if (nombre != null && !nombre.trim().isEmpty()) {
					vendedor = nombre;
				}
			}

			double monto = 0;
			if (datos.getColumnIndex(vendedor) >= 0) {
				Number actual = datos.getValue("Facturas", vendedor);
				if (actual != null) {
					monto = actual.doubleValue();
				}
			}
			datos.setValue(monto + f.getMontoTotal(), "Facturas", vendedor);
		}

		return datos;
	}

	private boolean dentroDeRango(Date fecha, Date desde, Date hasta) {
		if (fecha == null) {
			return false;
		}
		if (desde != null && fecha.before(desde)) {
			return false;
		}
		if (hasta != null && fecha.after(hasta)) {
			return false;
		}
		return true;
	}
}