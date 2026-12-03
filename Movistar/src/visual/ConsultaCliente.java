package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Cliente;
import logico.Factura;
import logico.Movistar;
import logico.Plan;

import javax.swing.DefaultListModel;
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
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import java.awt.Color;

public class ConsultaCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Cliente cliente;
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textCedula;
	private JTextField textTelefono;
	private JTextField textUsuario;
	private JTable tableFacturas;
	private JTable tableContratados;
	private DefaultTableModel modeloContratados;
	private DefaultTableModel modeloFacturas;
	private ArrayList<Plan> contratadosVista = new ArrayList<>();
	private ArrayList<Factura> facturasVista = new ArrayList<>();
	private JTextField textField;
	private JTextField textField_1;
	 
	public ConsultaCliente(java.awt.Window owner, Cliente cliente) {
		super(owner);
		for(Factura refresh: Movistar.getInstance().getLasFacturas()) {
			refresh.actualizarVencimiento(null);
		}
		setModal(true);
		setLocationRelativeTo(owner);
		modeloContratados = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloContratados.addColumn("ID");
		modeloContratados.addColumn("Nombre");
		modeloContratados.addColumn("Precio");
		modeloFacturas = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloFacturas.addColumn("ID");
		modeloFacturas.addColumn("Monto");
		modeloFacturas.addColumn("Estado");
		setTitle("Consulta Cliente");
		this.cliente = cliente;
		setBounds(100, 100, 798, 607);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(SystemColor.inactiveCaptionBorder);
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(338, 149, 186, 300);
		
		JLabel lblNewLabel = new JLabel("Planes Contratados");
		lblNewLabel.setBounds(338, 123, 137, 19);
		lblNewLabel.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JPanel panel = new JPanel();
		panel.setBounds(12, 123, 298, 323);
		panel.setBackground(SystemColor.text);
		panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		
		JLabel lblPlanesDisponibles = new JLabel("Facturas");
		lblPlanesDisponibles.setBounds(555, 124, 140, 17);
		lblPlanesDisponibles.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(555, 149, 186, 300);
		
		JLabel lblDeudaTotal = new JLabel("Deuda Total:");
		lblDeudaTotal.setBounds(453, 475, 98, 17);
		lblDeudaTotal.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		textField = new JTextField();
		textField.setBackground(Color.WHITE);
		textField.setBounds(555, 464, 186, 40);
		textField.setEditable(false);
		textField.setColumns(10);
		double dato = Movistar.getInstance().consultarDeuda(cliente.getId());
		textField.setText(String.valueOf(dato));
		
		tableContratados = new JTable(modeloContratados);
		scrollPane.setViewportView(tableContratados);
		
		tableFacturas = new JTable(modeloFacturas);
		scrollPane_1.setViewportView(tableFacturas);
		contentPanel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Datos Cliente");
		lblNewLabel_1.setForeground(SystemColor.text);
		lblNewLabel_1.setBounds(14, 2, 94, 32);
		lblNewLabel_1.setFont(new Font("Lucida Grande", Font.BOLD, 14));
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNombre.setBounds(14, 52, 85, 16);
		
		textNombre = new JTextField();
		textNombre.setBackground(Color.WHITE);
		textNombre.setBounds(14, 75, 131, 32);
		textNombre.setEditable(false);
		textNombre.setColumns(10);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblApellido.setBounds(157, 52, 85, 16);
		
		textApellido = new JTextField();
		textApellido.setBackground(Color.WHITE);
		textApellido.setBounds(157, 75, 129, 32);
		textApellido.setEditable(false);
		textApellido.setColumns(10);
		
		JLabel lblCdula = new JLabel("C\u00E9dula");
		lblCdula.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCdula.setBounds(14, 131, 85, 16);
		
		textCedula = new JTextField();
		textCedula.setBackground(Color.WHITE);
		textCedula.setBounds(14, 154, 131, 32);
		textCedula.setEditable(false);
		textCedula.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Tel\u00E9fono");
		lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTelefono.setBounds(157, 131, 85, 16);
		
		textTelefono = new JTextField();
		textTelefono.setBackground(Color.WHITE);
		textTelefono.setBounds(157, 154, 129, 32);
		textTelefono.setEditable(false);
		textTelefono.setColumns(10);
		
		JLabel lblUsuari = new JLabel("Usuario");
		lblUsuari.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblUsuari.setBounds(157, 215, 85, 16);
		
		textUsuario = new JTextField();
		textUsuario.setBackground(Color.WHITE);
		textUsuario.setBounds(157, 244, 129, 28);
		textUsuario.setEditable(false);
		textUsuario.setColumns(10);
		textNombre.setText(cliente.getNombre());
		textApellido.setText(cliente.getApeliidos());
		textCedula.setText(cliente.getCedula());
		textTelefono.setText(cliente.getTelefono());
		textUsuario.setText(cliente.getUsuario());
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblEstado.setBounds(14, 215, 85, 16);
		
		textField_1 = new JTextField();
		textField_1.setBackground(Color.WHITE);
		textField_1.setBounds(14, 244, 131, 28);
		textField_1.setText(cliente.isContratoActivo() ? "Activo" : "Inactivo");
		textField_1.setEditable(false);
		textField_1.setColumns(10);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.textHighlight);
		panel_2.setBounds(2, 2, 296, 37);
		contentPanel.add(panel);
		panel.setLayout(null);
		panel.add(lblNewLabel_1);
		panel.add(lblNombre);
		panel.add(lblApellido);
		panel.add(textNombre);
		panel.add(textApellido);
		panel.add(textCedula);
		panel.add(lblCdula);
		panel.add(lblEstado);
		panel.add(lblUsuari);
		panel.add(lblTelefono);
		panel.add(textTelefono);
		panel.add(textField_1);
		panel.add(textUsuario);
		panel.add(panel_2);
		contentPanel.add(lblNewLabel);
		contentPanel.add(scrollPane);
		contentPanel.add(lblDeudaTotal);
		contentPanel.add(lblPlanesDisponibles);
		contentPanel.add(scrollPane_1);
		contentPanel.add(textField);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.textHighlight);
		panel_1.setBounds(0, 0, 780, 86);
		contentPanel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("Ar\u00E9a de Consulta");
		lblNewLabel_2.setForeground(SystemColor.text);
		lblNewLabel_2.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 17));
		lblNewLabel_2.setBounds(22, 25, 212, 48);
		panel_1.add(lblNewLabel_2);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(SystemColor.inactiveCaptionBorder);
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
			}
			{
				JButton cancelButton = new JButton("Cerrar");
				cancelButton.setForeground(Color.WHITE);
				cancelButton.setBackground(Color.RED);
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
		
		cargarTablas(cliente);
		
	}


	private void cargarTablas(Cliente cliente) {
		modeloContratados.setRowCount(0);
		modeloFacturas.setRowCount(0);
		contratadosVista.clear();
		facturasVista.clear();

		ArrayList<Plan> contratados = cliente.getPlanesContratados();
		ArrayList<Factura> facturas = Movistar.getInstance().facturasCliente(cliente.getId());

		for (Plan p : contratados) {
			contratadosVista.add(p);
			modeloContratados.addRow(new Object[]{
					p.getId(),
				p.getNombre(),
				p.calcularPrecio()
			});
		}

		for (Factura p : facturas) {
				String estado = "-";
				if(p.isPagada()) {
					estado = "Pagada";
				}else if(!p.isPagada() && p.isVencida()) {
					estado = "Vencida";
				}else {
					estado = "Pendiente";
				}
				facturasVista.add(p);
				modeloFacturas.addRow(new Object[]{
					p.getId(),
					p.getMontoTotal(),
					estado,
				});
			
		}
	}
}
