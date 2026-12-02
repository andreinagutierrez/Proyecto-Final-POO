package logico;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Factura implements Serializable{

	private static final long serialVersionUID = 1L;
	private int id;
	private Date fechaEmision;
	private Cliente cliente;
	private Personal vendedor;
	private String sucursal;
	private ArrayList<Plan> planesFacturados;
	private double montoTotal;
	private double subtotal;
	private double itbis;
	public static final double TASA_ITBIS = 0.18;
	private boolean pagada;
	private Date fechaPago;
	private Date fechaCorte;
	private boolean vencida;
	
	public Factura(int id, Cliente cliente, Personal vendedor) {
		super();
		this.id = id;
		this.fechaEmision = new Date();
		this.cliente = cliente;
		this.vendedor = vendedor;
		this.sucursal = vendedor.getSucursal();
		this.planesFacturados = new ArrayList<>();
		for(Plan p: cliente.getPlanesContratados()) {
			if(p != null) {
				planesFacturados.add(p.copiarParaFactura());
			}
		}
		recalcular();
		this.pagada = false;
		this.fechaCorte = calcularFechaCorte(fechaEmision, 30);
		this.vencida = false;
	}
	private void recalcular() {
		this.subtotal = (calcularSubtotal());
		this.itbis = (this.subtotal * TASA_ITBIS);
		this.montoTotal = (this.subtotal + this.itbis);
	}
	private double calcularSubtotal() {
		double total = 0.0;
		for(Plan p: planesFacturados) {
			total += p.calcularPrecio();
		}
		return total;
	}
	public Date getFechaPago() {
		return fechaPago;
	}
	public void marcarPagada() {
		if(!this.pagada) {
			pagada = true;
			fechaPago = new Date();
			vencida = false;
		}
	}
	public String getSucursal() {
		return sucursal;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public Personal getVendedor() {
		return vendedor;
	}
	public void setVendedor(Personal vendedor) {
		this.vendedor = vendedor;
	}
	public ArrayList<Plan> getPlanesFacturados() {
		return planesFacturados;
	}
	public void agregarPlan(Plan p) {
		if(p != null) {
			planesFacturados.add(p.copiarParaFactura());
		}
		recalcular();
	}
	public double getItbis() {
		return itbis;
	}
	public double getSubtotal() {
		return subtotal;
	}
	public double getMontoTotal() {
		return montoTotal;
	}
	public boolean isPagada() {
		return pagada;
	}
	public void setPagada(boolean pagada) {
		this.pagada = pagada;
	}
	private Date calcularFechaCorte(Date emision, int dias) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(emision);
		cal.add(Calendar.DAY_OF_MONTH, dias);
		return cal.getTime();
	}

	public Date getFechaCorte() {
		return fechaCorte;
	}

	public boolean isVencida() {
		return vencida;
	}

	public void actualizarVencimiento(Date fechaRefe) {
		if (this.pagada) {
	        this.vencida = false;
	        return;
	    }
	    Date hoy = (fechaRefe != null) ? fechaRefe : new Date();
	    this.vencida = (this.fechaCorte != null) && hoy.after(this.fechaCorte);
	}
	
}
