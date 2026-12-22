package datos;
import java.util.Arrays;

import model.Sospechoso;
public class Datos_Sospechoso {
	private Sospechoso []  listaSospechoso= new Sospechoso [10]; 
	private int numSospechoso;
	public Datos_Sospechoso() {
		super();
	}
	public Datos_Sospechoso(Sospechoso[] listaSospechoso) {
		super();
		this.listaSospechoso = listaSospechoso;
		this.numSospechoso=0;
	} 
	
	public void  Sospechoso(){
		listaSospechoso[0] = new Sospechoso(1,"Ana", "Patio", false, true, 1);
		listaSospechoso[1] = new Sospechoso(2, "Luis", "Biblioteca", true, false, 1);
		listaSospechoso[2] = new Sospechoso(3, "Marta", "Patio", true, false, 1);
		listaSospechoso[3] = new Sospechoso(4, "Carlos", "Cafetería", false, false, 2); 
		listaSospechoso[4] = new Sospechoso(5, "Lucía", "Patio", false, true, 2);
	    listaSospechoso[5] = new Sospechoso(6, "Pedro", "Biblioteca", false, false, 2);
	    listaSospechoso[6]=new Sospechoso(7, "Sofia", "Laboratorio", false, true, 3); 
	    listaSospechoso[7]=new Sospechoso(8,"Elena", "Cafetería", false, false, 3); 
	    listaSospechoso[8]=new Sospechoso(9, "Javier","Laboratorio", false, false, 3); 
        numSospechoso = 9;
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
	
	public DatosSospechoso() {
		//CASO 1
		listaSospechoso[0]=new Sospechoso(1,"Ana", "Patio", false, true, 1); 
		listaSospechoso[1]=new Sospechoso(2, "Luis", "Biblioteca", true, false, 1);
		listaSospechoso[2]=new Sospechoso(3, "Marta", "Patio", true, false, 1);
		//CASO 2
		listaSospechoso[3]=new Sospechoso(4, "Carlos", "Cafetería", false, false, 2); 
		listaSospechoso[4] = new Sospechoso(5, "Lucía", "Patio", false, true, 2);
	    listaSospechoso[5] = new Sospechoso(6, "Pedro", "Biblioteca", false, false, 2);
	    //CASO 3
	    listaSospechoso[6]=new Sospechoso(7, "Sofia", "Laboratorio", false, true, 3); 
	    listaSospechoso[7]=new Sospechoso(8,"Elena", "Cafetería", false, false, 3); 
	    listaSospechoso[8]=new Sospechoso(9, "Javier","Laboratorio", false, false, 3); 
	    
	}
	

}
