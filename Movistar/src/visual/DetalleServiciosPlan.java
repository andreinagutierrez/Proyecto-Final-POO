package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Plan;
import logico.Servicio;
import java.awt.SystemColor;
import java.awt.Color;

public class DetalleServiciosPlan extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTable table;
	private DefaultTableModel modelo;

	/**
	 * Create the dialog.
	 */
	public DetalleServiciosPlan(java.awt.Window owner,Plan planselec) {
		super(owner);
		setModal(true);
		setLocationRelativeTo(owner);
		setTitle("Detalle Plan");
		setBounds(100, 100, 467, 426);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.textHighlight);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		JScrollPane scrollPane = new JScrollPane();
		JLabel lblServiciosIncluidos = new JLabel("Servicios Incluidos");
		lblServiciosIncluidos.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(panel, GroupLayout.DEFAULT_SIZE, 455, Short.MAX_VALUE)
				.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 455, Short.MAX_VALUE)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(lblServiciosIncluidos, GroupLayout.PREFERRED_SIZE, 179, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(276, Short.MAX_VALUE))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_contentPanel.createSequentialGroup()
					.addComponent(panel, GroupLayout.PREFERRED_SIZE, 63, Short.MAX_VALUE)
					.addGap(10)
					.addComponent(lblServiciosIncluidos)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 225, GroupLayout.PREFERRED_SIZE))
		);
		{
			modelo = new DefaultTableModel(
				new Object[][] {},
				new String[] { "Servicio", "Detalle" }
			) {
				@Override
				public boolean isCellEditable(int row, int column) {
					return false;
				}
			};
			table = new JTable(modelo);
			scrollPane.setViewportView(table);
		}
		JLabel lblNewLabel = new JLabel("ID");
		lblNewLabel.setBounds(14, 15, 17, 17);
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		textField = new JTextField();
		textField.setBounds(14, 39, 116, 22);
		textField.setEditable(false);
		textField.setColumns(10);
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(151, 15, 92, 17);
		lblNombre.setForeground(SystemColor.text);
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 14));
		textField_1 = new JTextField();
		textField_1.setBounds(151, 39, 116, 22);
		textField_1.setEditable(false);
		textField_1.setColumns(10);
		JLabel lblPrecio = new JLabel("Precio");
		lblPrecio.setBounds(290, 15, 92, 17);
		lblPrecio.setForeground(SystemColor.text);
		lblPrecio.setFont(new Font("Tahoma", Font.BOLD, 14));
		textField_2 = new JTextField();
		textField_2.setBounds(290, 39, 116, 22);
		textField_2.setEditable(false);
		textField_2.setColumns(10);
		panel.setLayout(null);
		panel.add(lblNewLabel);
		panel.add(lblNombre);
		panel.add(lblPrecio);
		panel.add(textField);
		panel.add(textField_1);
		panel.add(textField_2);
		contentPanel.setLayout(gl_contentPanel);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setBackground(Color.RED);
				cancelButton.setForeground(SystemColor.text);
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

		cargarDatosPlan(planselec);
	}

	private void cargarDatosPlan(Plan planselec) {
		modelo.setRowCount(0);
		if (planselec == null) {
			return;
		}

		textField.setText(String.valueOf(planselec.getId()));
		textField_1.setText(planselec.getNombre());
		textField_2.setText(String.format("$%.2f", planselec.getPrecioMensual()));

		ArrayList<Servicio> servicios = planselec.getServiciosIncluidos();
		if (servicios == null || servicios.isEmpty()) {
			modelo.addRow(new Object[] { "Sin servicios", "Este plan no tiene servicios incluidos" });
			return;
		}

		for (Object s : servicios) {
			
			 Servicio serv = (Servicio) s;
			 modelo.addRow(new Object[] { serv.getNombre(), serv.calcularPrecio() });
			
		}
	}
}