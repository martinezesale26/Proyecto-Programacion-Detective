package principal;
import model.Sospechoso;
import model.Usuario;
import controller.Controller_Puntos;
import controller.Controller_Sospechoso;
import crud.Crud_Sospechoso;
import crud.Crud_Usuario;
import datos.Datos_Sospechoso;
import datos.Datos_Usuario;
import utilidades.Leer;
import vista.Consola; 
public class Principal {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Datos_Usuario datosUsu= new Datos_Usuario();
		Datos_Sospechoso datosSos= new Datos_Sospechoso();
		Crud_Usuario crudUsu = new Crud_Usuario(datosUsu);
        Crud_Sospechoso crudSos = new Crud_Sospechoso(datosSos);
        Controller_Sospechoso ctrlSos = new Controller_Sospechoso();
        Controller_Puntos ctrlPunt= new Controller_Puntos();
        Consola vista = new Consola();
        
        String nombre;
        int opcion, id, idAcusado;
        int casoActual=1, totalCasos=3;
        boolean ganador;
        
        
        System.out.println("Bienvenido al Juego de Detectives");
        System.out.println("Diga su nombre");
        nombre=Leer.dato();
        System.out.println("Diga su número de identificación");
        id=Leer.datoInt();
        crudUsu.agregarUsuario(new Usuario(id, nombre));
        Usuario jugadorActual= new Usuario(id, nombre);
        do {
        	vista.consolaPrincipal();
        	opcion=Leer.datoInt();
        	
        	switch (opcion) {
	        	case 1:
	        		 System.out.println("Diga su nombre");
	        	        nombre=Leer.dato();
	        	        System.out.println("Diga su número de identificación");
	        	        id=Leer.datoInt();
	        	       crudUsu.agregarUsuario(new Usuario(id, nombre));
	        	        break;
	        	case 2:
	        		System.out.println("Introduzca el número de identificación del ususario que desea cambiar");
	        		id=Leer.datoInt();
	        		System.out.println("Indique el nuevo nombre");
	        		nombre=Leer.dato();
	        		crudUsu.actualizarUsuario(id, nombre);
	        		break;
	        	case 3:
	        		do {
	        		vista.menuJuego();
	        		opcion=Leer.datoInt();
	        		switch (opcion) {
		        		case 1:
		        			vista.mostrarDescripcionCaso(casoActual);
		        			break;
		        		case 2:
		        			Sospechoso[] caso= crudSos.buscarPorCaso(casoActual);
		        			System.out.println("Caso: "+casoActual+"| Sospechosos: "+caso.length);
		        			vista.mostrarSospechoso(caso, caso.length, casoActual);
		        			break;
		        		case 3:
		        			ctrlSos.usarPista(jugadorActual);
		        			vista.mostrarPistasPorCaso(casoActual);
		        			break;
		        		case 4:
		        			System.out.println("Pulsa el id del sospechoso al que acusas");
		        			idAcusado=Leer.datoInt();
		        			Sospechoso acusado= crudSos.buscarSospechoso(idAcusado);
		        			
		        			ganador= ctrlSos.comprobarAcusacion(acusado, jugadorActual);
		        			
		        			if(ganador) {
		        				if(casoActual < totalCasos) {
		        					casoActual++;
		        					System.out.println("¡Pasa al siguiente nivel!");
		        				}else {
		        					System.out.println("¡Has completado todos los casos!");
		        					System.out.println("ERES TODO UN DETECTIVE");
		        					opcion=0;
		        				}
		        			}
		        			break;
		        		case 0:
		        			System.out.println("Volviendo al menú principal");
		        			break;
		        			default:
		        				System.out.println("Opción no valida");		
	        		}
	        		}while (opcion!=0);
	        	case 4:
	        		break;
	        	case 0:
	        		
        	}
        	
        }while (opcion!=0);
        
        
        
        
}
}
