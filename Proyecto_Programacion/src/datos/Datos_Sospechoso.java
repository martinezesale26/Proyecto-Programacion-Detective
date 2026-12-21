package datos;
import java.util.Arrays;

import model.Sospechoso;
public class Datos_Sospechoso {
	private Sospechoso []  listaSospechoso= new Sospechoso [10]; 
	private int numSospechoso;
	public Datos_Sospechoso() {
		super();
	}
	public Datos_Sospechoso(Sospechoso[] listaSospechoso, int numSospechoso) {
		super();
		this.listaSospechoso = listaSospechoso;
		this.numSospechoso = numSospechoso;
	} 
	
	public void  Sospechoso(){
		listaSospechoso[0] = new Sospechoso(1,"Ana", "Patio", false, false);
		listaSospechoso[1] = new Sospechoso(2, "Luis", "Biblioteca", true, false);
		listaSospechoso[2] = new Sospechoso(3, "Marta", "Patio", true, false);
		listaSospechoso[3] = new Sospechoso(4, "Carlos", "Cafetería", false, false); 
		listaSospechoso[4] = new Sospechoso(5, "Lucía", "Patio", false, true);
	    listaSospechoso[5] = new Sospechoso(6, "Pedro", "Biblioteca", false, false);
        numSospechoso = 6;
	}
	public Sospechoso[] getListaSospechoso() {
		return listaSospechoso;
	}
	public void setListaSospechoso(Sospechoso[] listaSospechoso) {
		this.listaSospechoso = listaSospechoso;
	}
	public int getNumSospechoso() {
		return numSospechoso;
	}
	public void setNumSospechoso(int numSospechoso) {
		this.numSospechoso = numSospechoso;
	}
	@Override
	public String toString() {
		return "Datos_Sospechoso [listaSospechoso=" + Arrays.toString(listaSospechoso) + ", numSospechoso="
				+ numSospechoso + "]";
	}
	

}
