package crud;
import datos.Datos_Usuario;
import model.Usuario;
public class Crud_Usuario {
	private Datos_Usuario datos;
	
	public Crud_Usuario(Datos_Usuario datos) {
		this.datos=datos;
	}

	public void agregarUsuario(Usuario nuevo) {
	    if (datos.getNumUsuarios() < datos.getListaUsuarios().length) {
	        datos.getListaUsuarios()[datos.getNumUsuarios()] = nuevo;
	        datos.setNumUsuarios(datos.getNumUsuarios()+ 1);
	    } else {
	        System.out.println("No se pueden añadir más usuarios, lista llena.");
	    }
	}
	
	public Usuario buscarUsuario(int id) {
		for (int i=0; i<datos.getNumUsuarios();i++) {
			if (datos.getListaUsuarios()[i].getId() == id) {
				return datos.getListaUsuarios()[i];
			}
		}
		return null;
	}
	
	public boolean actualizarUsuario(int id, String nuevoNombre) {
        Usuario u = buscarUsuario(id);
        if (u != null) {
            u.setNombre(nuevoNombre);
            return true;
        }
        return false;
    }
	
	public Usuario buscarConMasPuntos() {
		if(datos.getNumUsuarios()==0) {
			return null; 
		}
		Usuario max=datos.getListaUsuarios()[0]; 
		for (int i=0; i<datos.getNumUsuarios(); i++) {
			if(datos.getListaUsuarios()[i].getPuntos()>max.getPuntos()) {
				max=datos.getListaUsuarios()[i]; 
			}
		}
		return max; 
	}
	
	public Usuario [] buscarPorMasDePuntos(int limite) {
		int contador=0; 
		int indice=0; 
		
		for(int i=0; i<datos.getNumUsuarios(); i++) {
			if(datos.getListaUsuarios()[i].getPuntos()>limite) {
				contador++; 
			}
		}
		Usuario[] resultado=new Usuario[contador]; 
		for(int i=0; i<datos.getNumUsuarios(); i++) {
			if(datos.getListaUsuarios()[i].getPuntos()>limite) {
				resultado [indice]=datos.getListaUsuarios()[i]; 
				indice++; 
			}
			
		}
		return resultado; 
	}

}
