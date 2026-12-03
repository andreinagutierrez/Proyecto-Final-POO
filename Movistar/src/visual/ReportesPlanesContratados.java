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
import java.awt.SystemColor;
import java.awt.Color;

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
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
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
		lblNewLabel.setBounds(12, 0, 64, 52);
		lblNewLabel.setIcon(new ImageIcon(ReportesPlanesContratados.class.getResource("/images/movistar_Blanco.png")));
		JLabel lblNewLabel_1 = new JLabel("Planes Contratados");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setBounds(77, 15, 182, 25);
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 15));
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		contentPanel.setLayout(gl_contentPanel);

		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
		buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);

		JButton cancelButton = new JButton("Cerrar");
		cancelButton.setBackground(Color.RED);
		cancelButton.setForeground(SystemColor.text);
		cancelButton.setFont(new Font("Verdana", Font.BOLD, 14));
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