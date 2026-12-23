package model;

public class Sospechoso {
	private int id;
	private String nombre;
	private String lugar;
	private boolean coartada;
	private boolean culpable;
	private int numCaso;
	private String coartadaFrase;
	public Sospechoso(int id, String nombre, String lugar, boolean coartada, boolean culpable, int numCaso,
			String coartadaFrase) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.lugar = lugar;
		this.coartada = coartada;
		this.culpable = culpable;
		this.numCaso = numCaso;
		this.coartadaFrase = coartadaFrase;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getLugar() {
		return lugar;
	}
	public void setLugar(String lugar) {
		this.lugar = lugar;
	}
	public boolean isCoartada() {
		return coartada;
	}
	public void setCoartada(boolean coartada) {
		this.coartada = coartada;
	}
	public boolean isCulpable() {
		return culpable;
	}
	public void setCulpable(boolean culpable) {
		this.culpable = culpable;
	}
	public int getNumCaso() {
		return numCaso;
	}
	public void setNumCaso(int numCaso) {
		this.numCaso = numCaso;
	}
	public String getCoartadaFrase() {
		return coartadaFrase;
	}
	public void setCoartadaFrase(String coartadaFrase) {
		this.coartadaFrase = coartadaFrase;
	}
	@Override
	public String toString() {
		return "Sospechoso [id=" + id + ", nombre=" + nombre + ", lugar=" + lugar + ", coartadaFrase=" + coartadaFrase + "]";
	}
	

}
