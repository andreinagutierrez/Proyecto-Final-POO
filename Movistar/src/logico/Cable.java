package logico;

public class Cable extends Servicio{
	
	private static final long serialVersionUID = 1L;
	private int cantCanales;
	
	public Cable(int id, String nombre, double precioBase, int cantCanales) {
		super(id, nombre, precioBase);
		this.cantCanales = cantCanales;
	}
	
	public int getCantCanales() {
		return cantCanales;
	}

	public void setCantCanales(int cantCanales) {
		this.cantCanales = cantCanales;
	}


	@Override
	public double calcularPrecio() {
		return precioBase + (cantCanales * 10);
	}

	@Override
	public Servicio copiarParaFactura() {
		Cable copia = new Cable(id, nombre, precioBase, cantCanales);
		return copia;
	}
	
}
