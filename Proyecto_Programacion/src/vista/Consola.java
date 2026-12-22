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
		System.out.println("Pulsa 0 para salir");
		}
	
	public void mostrarSospechoso (Sospechoso [] lista, int cantidad) {
		for (int i=0; i< cantidad; i++) {
			System.out.println(lista[i]);
		}
	}
	
	public void mostrarPistas() {
		System.out.println("===================");
		System.out.println("   PISTA DEL CASO  ");
		System.out.println("===================");
		System.out.println("El culpable no tiene coartada");
		System.out.println("Fue visto en el Patio");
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

	public void consolaCreador(int opcion) {
		System.out.println("Pulsa 1 para ver lista de participantes");
		System.out.println("Pulsa 2 para buscar partidipante por id");
		System.out.println("Pulsa 3 el para ver el jugador con más puntos");
		System.out.println("Pulsa 4 para ver la lista de participantes que tienen más de 3000 puntos");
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

}
