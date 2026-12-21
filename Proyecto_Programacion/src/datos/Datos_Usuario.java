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
		listaUsuarios[0]=new Usuario("Juan", 1, 1500); 
		listaUsuarios[1]=new Usuario("María", 2); 
		listaUsuarios[2]=new Usuario("Carlos", 3, 2350); 
		listaUsuarios[3]=new Usuario("Ana", 4, 1800); 
		listaUsuarios[4]=new Usuario("Lucía", 5, 3200); 
		listaUsuarios[5]=new Usuario("Carla", 6, 5000); 
		
		numUsuarios=6; 
	}
	
	

}
