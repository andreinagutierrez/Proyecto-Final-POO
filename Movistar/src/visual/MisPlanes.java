package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Cliente;
import logico.Movistar;
import logico.Plan;
import java.awt.SystemColor;
import java.awt.Font;
import java.awt.Color;

public class MisPlanes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private DefaultTableModel modelo;

	/**
	 * Create the dialog.
	 */
	public MisPlanes() {
		setTitle("Mis Planes");
		setBounds(100, 100, 507, 329);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBounds(5, 5, 479, 50);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(5, 62, 479, 167);
		{
			modelo = new DefaultTableModel(
				new Object[][] {},
				new String[] { "ID", "Plan", "Precio" }
			) {
				@Override
				public boolean isCellEditable(int row, int column) {
					return false;
				}
			};
			table = new JTable(modelo);
			scrollPane.setViewportView(table);
		}
		contentPanel.setLayout(null);
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(14, 0, 64, 52);
		lblNewLabel.setIcon(new ImageIcon(MisPlanes.class.getResource("/images/movistar_Blanco.png")));
		JLabel lblNewLabel_1 = new JLabel("Listado de mis Planes");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(90, 15, 212, 16);
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNewLabel_1);
		contentPanel.add(panel);
		contentPanel.add(scrollPane);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Mostrar");
				okButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				okButton.setForeground(SystemColor.text);
				okButton.setBackground(SystemColor.textHighlight);
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						mostrarDetalle();
					}

				});
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setBackground(Color.RED);
				cancelButton.setForeground(SystemColor.controlLtHighlight);
				cancelButton.setFont(new Font("Tahoma", Font.BOLD, 14));
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}

		cargarPlanes(false);
	}

	private void mostrarDetalle() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(
				this,
				"Selecciona un plan para ver sus servicios.",
				"Servicios del Plan",
				JOptionPane.INFORMATION_MESSAGE
			);
			return;
		}

		Cliente cli = Movistar.getClienteActual();
		if (cli == null || cli.getPlanesContratados() == null) {
			return;
		}

		Object idObj = modelo.getValueAt(fila, 0);
		Plan planSeleccionado = null;

		for (Plan p : cli.getPlanesContratados()) {
			if (String.valueOf(p.getId()).equals(String.valueOf(idObj))) {
				planSeleccionado = p;
				break;
			}
		}

		if (planSeleccionado == null && fila < cli.getPlanesContratados().size()) {
			planSeleccionado = cli.getPlanesContratados().get(fila);
		}

		if (planSeleccionado == null) {
			JOptionPane.showMessageDialog(
				this,
				"No se pudo encontrar el plan seleccionado.",
				"Error",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}

		DetalleServiciosPlan dialog = new DetalleServiciosPlan(this, planSeleccionado);
		dialog.setModal(true);
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);
	}
	private void cargarPlanes(boolean mostrarAvisoVacio) {
		modelo.setRowCount(0);
		Cliente cli = Movistar.getClienteActual();

		if (cli == null) {
			if (mostrarAvisoVacio) {
				JOptionPane.showMessageDialog(
					this,
					"No hay un cliente en sesi\u00f3n.",
					"Aviso",
					JOptionPane.INFORMATION_MESSAGE
				);
			}
			return;
		}

		List<Plan> planes = cli.getPlanesContratados();
		if (planes == null || planes.isEmpty()) {
			if (mostrarAvisoVacio) {
				JOptionPane.showMessageDialog(
					this,
					"No tienes planes registrados.",
					"Mis Planes",
					JOptionPane.INFORMATION_MESSAGE
				);
			}
			return;
		}

		for (Plan p : planes) {
			modelo.addRow(new Object[] {
				p.getId(),
				p.getNombre(),
				String.format("$%.2f", p.getPrecioMensual())
			});
		}
	}
}