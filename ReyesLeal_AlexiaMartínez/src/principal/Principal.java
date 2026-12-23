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
import java.util.Random;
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
        int opcion, id, idAcusado, opcionJugador, opcionCreador, opcionBol;
        int casoActual=1, totalCasos=3;
        boolean ganador;
		int idS, idU; 
		String nom; 
		String lugar; 
		boolean coartada; 
		boolean culpable; 
		int numCaso; 
		String coartadaFrase; 
		int limite=3000; 
		String usuario; 
		String contraseña="123456";  
		String contraseñaIntroducida;
        
        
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
	        		opcionJugador=Leer.datoInt();
	        		switch (opcionJugador) {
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
			        					opcionJugador=0;
			        				}
			        			}
			        		break;
			        	case 0:
				        	System.out.println("Volviendo al menú principal");
				        	break;
				        default:
				        	System.out.println("Opción no valida");	
				        	break;
		        		}
		        		}while (opcionJugador!=0);
	        		break;
	        	case 4:
	        		System.out.println("Introduce su usuario"); 
	        		usuario=Leer.dato(); 
	        		System.out.println("Introduce la contraseña");
	        		contraseñaIntroducida=Leer.dato(); 
	        		if(contraseñaIntroducida.equalsIgnoreCase(contraseña)) {
		        		do {
		        			vista.consolaCreador();
		        			opcionCreador=Leer.datoInt(); 
		        			switch(opcionCreador){
		        			case 1: 
		        				System.out.println("Introduce el ID del nuevo sospechoso");
		        				idS=Leer.datoInt(); 
		        				System.out.println("Introduce el nombre");
		        				nom=Leer.dato(); 
		        				System.out.println("Introduce el lugar");
		        				lugar=Leer.dato(); 
		        				System.out.println("¿Tiene cuartada?(1=Sí //2=No)");
		        				opcionBol=Leer.datoInt(); 
		        				if(opcionBol==1) {
		        					coartada=true; 
		        				}else {
		        					coartada=false; 
		        				}
		        				System.out.println("¿Es culpable?(1=Sí // 2=No)");
		        				opcionBol=Leer.datoInt(); 
		        				if(opcionBol==1) {
		        					culpable=true; 
		        				}else {
		        					culpable=false; 
		        				}
		        				System.out.println("¿A qué caso pertenece?(1,2 o 3)");
		        				numCaso=Leer.datoInt();
		        				System.out.println("Ecriba la frase de su cuartada"); 
		        				coartadaFrase=Leer.dato(); 
		        				crudSos.agregarSospechoso(new Sospechoso(idS, nom, lugar, coartada, culpable, numCaso,coartadaFrase)); 
		        				break; 
		        			case 2: 
		        				System.out.println("--------------LISTA DE PARTICIPANTES---------------"); 
		        				Usuario [] lista= datosUsu.getListaUsuarios();
		        				for (int i = 0; i < datosUsu.getNumUsuarios(); i++) {
		        				    System.out.println("ID: " + lista[i].getId() + "| Nombre: "+lista[i].getNombre()+ "| Puntos: " + lista[i].getPuntos());
		        				}
		        				break; 
		        			case 3:
		        				System.out.println("Introduzca el id del participante: "); 
		        				idU=Leer.datoInt(); 
		        				Usuario encontrado=crudUsu.buscarUsuario(idU); 
		        				if(encontrado!=null) {
		        					System.out.println("ID: "+encontrado.getId()+ "| Nombre: "+encontrado.getNombre()+ "| Puntos: "+encontrado.getPuntos());
		        				}else {
		        					System.out.println("Usuario no encontrado"); 
		        				}
		        				break; 
		        			case 4: 
		        				Usuario max=crudUsu.buscarConMasPuntos(); 
		        				if (max!=null) {
		        					System.out.println("El participante con más puntos es: ID " + max.getId() + "| Nombre: "+max.getNombre()+ "| Puntos: " + max.getPuntos());
		        				}else {
		        					System.out.println("No hay participantes registrados"); 
		        				}
		        				break; 
		        			case 5: 
		        				Usuario [] masDe3000=crudUsu.buscarPorMasDePuntos(limite); 
		        				for (int i = 0; i < masDe3000.length; i++) {
		        			        System.out.println("ID: " + masDe3000[i].getId() + "| Nombre: "+masDe3000[i].getNombre()+ "| Puntos: " + masDe3000[i].getPuntos());
		        			    }
		        				break; 
		        			case 0: 
		        				System.out.println("Saliendo de la zona del creador ..."); 
		        				break; 
		        			default: 
		        				System.out.println("No existe esa opción"); 
		        				break; 
		        			}
		        			}while(opcionCreador!=0);
		        	}else {
		        		System.out.println("Contraseña incorrecta");
		        	}
	 
	        	case 0:
	        		System.out.println("Está saliendo del juego...");
	        		break;
	        	default:
	        		System.out.println("Esa opción no existe");
        	}
        }while (opcion!=0);
        System.out.println("¡Muchas gracias por usar este programa!"); 
        
        
        
     
        }
	}
