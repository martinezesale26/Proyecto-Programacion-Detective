package crud;
import datos.Datos_Sospechoso;
import model.Sospechoso;
public class Crud_Sospechoso {
	private Datos_Sospechoso datos; 
	
	
	
	
	public void agregarSospechoso(Sospechoso nuevo) {
		if(datos.getNumSospechoso()<datos.getListaSospechoso().length) {
			datos.getListaSospechoso()[datos.getNumSospechoso()]=nuevo;
			datos.setNumSospechoso(datos.getNumSospechoso()+1); 
		}
	}
	

}
