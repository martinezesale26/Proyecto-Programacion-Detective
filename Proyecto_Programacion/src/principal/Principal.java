package principal;
import utilidades.Leer;
import controller.Controller_Puntos;
import controller.Controller_Sospechoso;
import crud.Crud_Sospechoso;
import crud.Crud_Usuario;
import datos.Datos_Usuario;
import datos.Datos_Sospechoso;
import model.Usuario;
import model.Sospechoso;
import vista.consola; 
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int opcion=0; 
		consola c=new consola(); 
		do {
		c.consolaCreador(opcion);
		}while(opcion!=0); 
		
	}

}
