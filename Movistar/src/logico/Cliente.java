package logico;

import java.io.Serializable;
import java.util.ArrayList;

public class Cliente implements Serializable{

	private static final long serialVersionUID = 1L;
	private int id;
	private String nombre;
	private String apeliidos;
	private String cedula;
	private String telefono;
	private double deuda;
	private ArrayList<Plan> planesContratados;
	private boolean contratoActivo;
	private String usuario;
	private String clave;
	private boolean cuentaActiva;

	public Cliente(int id, String nombre, String apeliidos, String cedula, String telefono, double deuda, String usuario, String clave) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apeliidos = apeliidos;
		this.cedula = cedula;
		this.telefono = telefono;
		this.deuda = deuda;
		this.planesContratados = new ArrayList<>();
		this.contratoActivo = true;
		this.usuario = usuario;
		this.clave = clave;
		this.setCuentaActiva(false);
	}
	public String getCedula() {
		return cedula;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getClave() {
		return clave;
	}
	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApeliidos() {
		return apeliidos;
	}

	public void setApeliidos(String apeliidos) {
		this.apeliidos = apeliidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public double getDeuda() {
		return deuda;
	}

	public void setDeuda(double deuda) {
		this.deuda = deuda;
	}

	public ArrayList<Plan> getPlanesContratados() {
		return planesContratados;
	}

	public void contratarPlan(Plan nuevoPlan) {
		this.planesContratados.add(nuevoPlan);
	}

	public int getId() {
		return id;
	}
	
	public boolean isContratoActivo() {
		return contratoActivo;
	}

	public void setContratoActivo(boolean contratoActivo) {
		this.contratoActivo = contratoActivo;
	}

	public boolean agregarPlan(Plan p) {
	    if (p == null || tienePlan(p.getId())) {
	        return false;
	    }
	    planesContratados.add(p);
	    return true;
	}

	public boolean tienePlan(int idPlan) {
	    for (Plan p : planesContratados) {
	        if (p.getId() == idPlan) {
	            return true;
	        }
	    }
	    return false;
	}

	public boolean quitarPlan(int idPlan) {
		for(int ind = 0; ind < planesContratados.size(); ind++) {
			if(planesContratados.get(ind).getId() == idPlan) {
				planesContratados.remove(ind);
				return true;
			}
		}
		return false;
	}
	
	public void quitarTodosLosPlanes() {
	    planesContratados.clear();
	}

	public void aumentarDeuda(double montoTotal) {
		if(montoTotal > 0) {
			deuda += montoTotal;
		}
	}
	
	public void reducirDeuda(double monto) {
	    if (monto > 0) {
	        deuda -= monto;
	        if (deuda < 0) {
	            deuda = 0;
	        }
	    }
	}
	public boolean isCuentaActiva() {
		return cuentaActiva;
	}
	public void setCuentaActiva(boolean cuentaActiva) {
		this.cuentaActiva = cuentaActiva;
	}
}
