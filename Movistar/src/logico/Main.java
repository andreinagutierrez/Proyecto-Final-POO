package logico;

import java.io.File;
import java.util.Date;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Movistar m = Movistar.cargarDatos();
		System.out.println("Test");
		for(Personal e: m.getLosEmpleados()) {
			System.out.println("Empleado: " + e.getNombre());
		}
		for(Plan p: m.getLosPlanes()) {
			System.out.println("Plan: " + p.getNombre());
			System.out.println("Precio Mensual: " + p.calcularPrecio());
			for(Servicio s: p.getServiciosIncluidos()) {
				System.out.println("Servicio: " + s.getNombre());
				System.out.println("Precio Unitario: " + s.calcularPrecio());
			}
		}
//		Cliente clientePrueba = new Cliente(1, "Jane", "Doe", "12312124","Manoguayabo",13124124, "jaja","123");
//		m.registrarCliente(clientePrueba);
//		m.guardarDatos();
		//Comercial comercialPrueba = new Comercial(3, "comercial", "apellido", "123", new Date(), "@", "123", 12.0, true, "qsy", "123", "Santiago", 0, "no se", 0, "idk");
//		Factura facturaPrueba = new Factura(3, m.getLosClientes().get(0), comercialPrueba);
//		m.getLasFacturas().add(facturaPrueba);
		//m.registrarPersonal(comercialPrueba);
		//m.guardarDatos();
		
		for(Cliente c: m.getLosClientes()) {
			System.out.println("Cliente: " + c.getNombre());
		}
		File f = new File("movistar.dat");
		System.out.println("existe: " + f.exists());
		System.out.println("ruta completa: " + f.getAbsolutePath());
		for(Factura c: m.getLasFacturas()) {
			System.out.println("Factura: " + c.getId());
			System.out.println("Data: " + c.getVendedor().getUsuario() + " " + c.getVendedor().getClave());
		}

	}

}
