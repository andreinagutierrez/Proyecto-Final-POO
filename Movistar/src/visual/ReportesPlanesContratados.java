package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import logico.Cliente;
import logico.Movistar;
import logico.Plan;

public class ReportesPlanesContratados extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JPanel panelGraficoContenedor;
	private ChartPanel chartPanel;
	private JLabel lblSinDatos;
	private boolean ejecutando = true;

	/**
	 * Create the dialog.
	 */
	public ReportesPlanesContratados() {
		setTitle("Reporte Planes Contratados");
		setModal(false);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 672, 476);

		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));

		panelGraficoContenedor = new JPanel(new BorderLayout());
		lblSinDatos = new JLabel("No hay planes contratados.", JLabel.CENTER);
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
		lblNewLabel.setIcon(new ImageIcon(ReportesPlanesContratados.class.getResource("/images/miniatura.png")));
		JLabel lblNewLabel_1 = new JLabel("Planes Contratados");
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));

		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
				gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
						.addContainerGap()
						.addComponent(lblNewLabel)
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addComponent(lblNewLabel_1)
						.addContainerGap(450, Short.MAX_VALUE))
				);
		gl_panel.setVerticalGroup(
				gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
						.addContainerGap()
						.addComponent(lblNewLabel)
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
				.addGroup(Alignment.TRAILING, gl_panel.createSequentialGroup()
						.addContainerGap(17, Short.MAX_VALUE)
						.addComponent(lblNewLabel_1)
						.addGap(15))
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

		actualizarGrafico();
		threadUpdate();
	}

	private void threadUpdate() {
		// TODO Auto-generated method stub
		Thread hiloGrafico = new Thread(new Runnable() {
			public void run() {
				while (ejecutando) {
					try {
						Thread.sleep(2000);
						if (ejecutando) {
							SwingUtilities.invokeLater(new Runnable() {
								public void run() {
									actualizarGrafico();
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


	private void actualizarGrafico() {
		DefaultCategoryDataset datos = cargarDatos();

		if (datos.getColumnCount() == 0) {
			chartPanel = null;
			panelGraficoContenedor.removeAll();
			panelGraficoContenedor.add(lblSinDatos, BorderLayout.CENTER);
			panelGraficoContenedor.revalidate();
			panelGraficoContenedor.repaint();
			return;
		}

		JFreeChart chart = ChartFactory.createBarChart(
				"Planes Contratados",
				"Plan",
				"Cantidad",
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

	private DefaultCategoryDataset cargarDatos() {
		DefaultCategoryDataset datos = new DefaultCategoryDataset();

		for (Cliente c : Movistar.getInstance().getLosClientes()) {
			if (c == null || c.getPlanesContratados() == null) {
				continue;
			}

			for (Plan p : c.getPlanesContratados()) {
				if (p == null) {
					continue;
				}

				String nombre = p.getNombre();
				if (nombre == null || nombre.trim().isEmpty()) {
					nombre = "Sin nombre";
				}

				double cantidad = 0;
				if (datos.getColumnIndex(nombre) >= 0) {
					Number actual = datos.getValue("Clientes", nombre);
					if (actual != null) {
						cantidad = actual.doubleValue();
					}
				}
				datos.setValue(cantidad + 1, "Clientes", nombre);
			}
		}

		return datos;
	}
}