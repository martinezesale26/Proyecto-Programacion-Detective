package model;

public class Usuario {
	
	private String nombre;
	private int id;
	private int puntos;
	
	public Usuario(int id, String nombre, int puntos) {
		super();
		this.nombre = nombre;
		this.id = id;
		this.puntos = puntos; //Empiezan con mil puntos
	}
	public Usuario(int id, String nombre) {
		super();
		this.nombre = nombre;
		this.id = id;
		this.puntos = 1000; //Empiezan con mil puntos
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

	public int getPuntos() {
		return puntos;
	}

	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	
	
	
	

}
