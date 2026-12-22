package crud;
import datos.Datos_Sospechoso;
import model.Sospechoso;
public class Crud_Sospechoso {
	private Datos_Sospechoso datos; 
	
	public Crud_Sospechoso(Datos_Sospechoso datos) {
		super();
		this.datos = datos;
	}


	public void agregarSospechoso(Sospechoso nuevo) {
		if(datos.getNumSospechoso()<datos.getListaSospechoso().length) {
			datos.getListaSospechoso()[datos.getNumSospechoso()]=nuevo;
			datos.setNumSospechoso(datos.getNumSospechoso()+1); 
		}
	}
	
	public Sospechoso buscarSospechoso(int id) {
		for (int i=0; i<datos.getNumSospechoso(); i++) {
			if(datos.getListaSospechoso()[i].getId()==id) {
				return datos.getListaSospechoso()[i];
			}
		}
		return null;
	}
	
	public Sospechoso [] sinCortada() {
		int contador= 0;
		int indice= 0;
		
		for (int i=0; i<datos.getNumSospechoso(); i++) {
			if(!datos.getListaSospechoso()[i].isCuartada()) {
				contador ++;
			}
		}
		Sospechoso[] resultado= new Sospechoso [contador];
		
		for (int i=0; i< datos.getNumSospechoso(); i++) {
			if(!datos.getListaSospechoso()[i].isCuartada()) {
				resultado[indice]= datos.getListaSospechoso()[i];
				indice++;
			}
		}
		return resultado;
	}
	
	public Sospechoso [] buscarPorCaso(int numCaso) {
		int contador=0; 
		int indice=0; 
		for(int i=0; i<datos.getNumSospechoso(); i++) {
			if(datos.getListaSospechoso()[i].getNumCaso()==numCaso) {
				contador ++; 
			}
		}
		Sospechoso[] resultado=new Sospechoso[contador]; 
		for (int i=0; i<datos.getNumSospechoso(); i++) {
			if(datos.getListaSospechoso()[i].getNumCaso()==numCaso) {
				resultado[indice]=datos.getListaSospechoso()[i]; 
				indice++; 
			}
			
		}
		return resultado; 
	}

}
