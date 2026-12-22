package datos;
import java.util.Arrays;

import model.Usuario;
public class Datos_Usuario {
	private Usuario [] listaUsuarios=new Usuario[15]; 
	private int numUsuarios; 
	
	public Datos_Usuario() {
		super();
	}
	

	public Datos_Usuario(Usuario[] listaUsuarios, int numUsuarios) {
		super();
		this.listaUsuarios = listaUsuarios;
		this.numUsuarios = numUsuarios;
	}


	public Usuario[] getListaUsuarios() {
		return listaUsuarios;
	}


	public void setListaUsuarios(Usuario[] listaUsuarios) {
		this.listaUsuarios = listaUsuarios;
	}


	public int getNumUsuarios() {
		return numUsuarios;
	}


	public void setNumUsuarios(int numUsuarios) {
		this.numUsuarios = numUsuarios;
	}
	


	@Override
	public String toString() {
		return "Datos_Usuario [listaUsuarios=" + Arrays.toString(listaUsuarios) + ", numUsuarios=" + numUsuarios + "]";
	}


	public void Usuarios() {
		listaUsuarios[0]=new Usuario( 1,"Juan", 1500); 
		listaUsuarios[1]=new Usuario( 2,"María"); 
		listaUsuarios[2]=new Usuario(3,"Carlos", 2350); 
		listaUsuarios[3]=new Usuario( 4,"Ana", 1800); 
		listaUsuarios[4]=new Usuario(5,"Lucía", 3200); 
		listaUsuarios[5]=new Usuario(6,"Carla", 5000); 
		
		numUsuarios=6; 
	}
	
	

}
