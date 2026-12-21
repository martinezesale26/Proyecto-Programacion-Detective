package model;

public class Sospechoso {
	private String nombre;
	private int id;
	private String lugar;
	private boolean cuartada;
	private boolean culpable;
	public Sospechoso(String nombre, int id, String lugar, boolean cuartada, boolean culpable) {
		super();
		this.nombre = nombre;
		this.id = id;
		this.lugar = lugar;
		this.cuartada = cuartada;
		this.culpable = culpable;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLugar() {
		return lugar;
	}
	public void setLugar(String lugar) {
		this.lugar = lugar;
	}
	public boolean isCuartada() {
		return cuartada;
	}
	public void setCuartada(boolean cuartada) {
		this.cuartada = cuartada;
	}
	public boolean isCulpable() {
		return culpable;
	}
	public void setCulpable(boolean culpable) {
		this.culpable = culpable;
	}
	@Override
	public String toString() {
		return "Sospechoso [nombre=" + nombre + ", id=" + id + ", lugar=" + lugar + ", cuartada=" + cuartada
				+ ", culpable=" + culpable + "]";
	}
	
	
	

}
