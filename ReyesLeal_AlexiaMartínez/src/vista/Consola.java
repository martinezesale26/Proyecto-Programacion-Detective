package vista;
import model.Sospechoso;
import model.Usuario;
public class Consola {
	
	public void consolaPrincipal() {
		System.out.println("===========================================");
		System.out.println("            JUEGO DE DETECTIVE             ");
		System.out.println("===========================================");
		System.out.println("Pulsa 1 para agregar un nuevo usuario");
		System.out.println("Pulsa 2 para actualizar un usuario");
		System.out.println("Pulsa 3 para jugar al Juego del Detective");
		System.out.println("Pulsa 4 para entrar en la zona del creador");
		System.out.println("Pulsa 0 para salir");
		}
	
	public void mostrarSospechoso (Sospechoso [] lista, int cantidad, int casoActual) {
		for (int i=0; i< cantidad; i++) {
			if (lista[i].getNumCaso() == casoActual) {
				System.out.println(lista[i]);
			}
			
		}
	}
	
	public void mostraResultado(boolean ganador, Usuario jugador) {
		if (ganador== true) {
			System.out.println("  ¡FELICIDADES, HAS GANADO EL CASO!");
	        System.out.println("  Has atrapado al culpable (+30 puntos).");
		}else {
			System.out.println("  HAS PERDIDO... ESE NO ERA EL CULPABLE.");
	        System.out.println("  El criminal sigue suelto (-25 puntos).");
		}
	}
	
	public void menuJuego() {
		System.out.println("===========================================");
		System.out.println("                 DETECTIVE                 ");
		System.out.println("===========================================");
		System.out.println("Pulsa 1 para ver el caso");
		System.out.println("Pulsa 2 para ver los sospechosos");
		System.out.println("Pulsa 3 para ver las pistas");
		System.out.println("Pulsa 4 para dar el resultado");
		System.out.println("Pulsa 0 para salir");
		
	}

	public void consolaCreador() {
		System.out.println("============================================================================");
		System.out.println("                            ZONA DEL CREADOR");
		System.out.println("============================================================================");
		System.out.println("Pulsa 1 para añadir un sospechoso");
		System.out.println("Pulsa 2 para ver lista de participantes");
		System.out.println("Pulsa 3 para buscar partidipante por id");
		System.out.println("Pulsa 4 el para ver el jugador con más puntos");
		System.out.println("Pulsa 5 para ver la lista de participantes que tienen más de 3000 puntos");
	}
	
	
	public void mostrarDescripcionCaso(int casoActual) {
		System.out.println("---------------------------------------------------------------");
		System.out.println("                        CASO      "+casoActual);
		System.out.println("----------------------------------------------------------------");
		if(casoActual==1) {
			System.out.println("Han robado un portátil en el centro durante el recreo.");
			System.out.println("Alguien dejó una huella de barro cerca de la puerta del Patio.");
		}else if(casoActual==2) {
			System.out.println("Ha desaparacido el examen final antes de la clase.");
			System.out.println("El responsable fue visto rondando la zona de la Biblioteca.");
		}else if(casoActual==3) {
			System.out.println("Alguien ha saboteado el ordenador del profesor.");
			System.out.println("El incidente ocurrió justo después de usar el Laboratorio");
		}
	}

	public void mostrarUsuario(Usuario[]lista, int cantidad) {
		if(cantidad==0) {
			System.out.println("No hay participantes para mostrar.");
			return; 
		}
		for(int i=0; i<cantidad; i++) {
			System.out.println(lista[i]);
		}
	}
	public void mostrarPistasPorCaso(int casoActual) {
		System.out.println("==============================================");
	    System.out.println("        PISTAS DEL CASO " + casoActual + "    ");
		System.out.println("==============================================");
	    if (casoActual == 1) {
	        System.out.println("1. Alguien vio al culpable en el Patio.");
	        System.out.println("2. El culpable NO tiene una coartada confirmada.");
	    } else if (casoActual == 2) {
	    	System.out.println("Pista 1: Quien cometió el hecho no tuvo tiempo de quedarse en un sitio cerrado con gente.");
	    	System.out.println("Pista 2: Se encontraron restos de tierra húmeda y una hoja seca cerca de la escena, pero también hay manchas de café.");
	    } else if (casoActual == 3) {
	        System.out.println("1. El sabotaje ocurrió en el Laboratorio.");
	        System.out.println("2. El culpable se marchó con prisa después de entrar (no se quedó recogiendo apuntes).");
	    }
	}

}
