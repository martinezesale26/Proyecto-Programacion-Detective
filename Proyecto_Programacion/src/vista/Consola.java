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
		System.out.println("Pulsa 3 para ver las coartadas");
		System.out.println("Pulsa 4 para ver las pistas");
		System.out.println("Pulsa 5 para dar el resultado");
		System.out.println("Pulsa 0 para salir");
		
	}

	public void consolaCreador(int opcion) {
		System.out.println("============================================================================");
		System.out.println("                            ZONA DEL CREADOR");
		System.out.println("============================================================================");
		System.out.println("Pulsa 1 para ver lista de participantes");
		System.out.println("Pulsa 2 para buscar partidipante por id");
		System.out.println("Pulsa 3 el para ver el jugador con más puntos");
		System.out.println("Pulsa 4 para ver la lista de participantes que tienen más de 3000 puntos");
	}
	
	public void coartadasPrimerCaso() {
		System.out.println("Ana: Salí un momento al patio a coger aire... no vi ningún portátil ni a nadie más.");
		System.out.println("Luis: Estuve toda la hora estudiando en la biblioteca, el bibliotecario puede confirmarlo.");
		System.out.println("Marta: Estuve en el patio hablando con mi tutora durante todo el recreo. ");
	}
	
	public void coartadasSegundoCaso() {
		System.out.println("Carlos: Me tomé un bocadillo solo en la cafetería, pero no salí de allí. ");
		System.out.println("Lucía: Crucé por el patio para ir al baño... no sé nada del examen. ");
		System.out.println("Pedro: Fui a la biblioteca a devolver un libro y no vi nada raro. ");
	}
	
	public void coartadasTercerCaso() {
		System.out.println("Sofía: Solo entré un segundo al laboratorio a por mi cargador y salí enseguida. ");
		System.out.println("Elena: Me quedé en la cafetería escuchando música mientras tomaba un café.");
		System.out.println("Javier: Estuve recogiendo mis apuntes en el fondo del laboratorio y no toqué el ordenador. ");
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
	
<<<<<<< HEAD
	public void mostrarUsuario(Usuario[]lista, int cantidad) {
		if(cantidad==0) {
			System.out.println("No hay participantes para mostrar.");
			return; 
		}
		for(int i=0; i<cantidad; i++) {
			System.out.println(lista[i]);
		}
=======
	public void mostrarPistasPorCaso(int casoActual) {
		System.out.println("==============================================");
	    System.out.println("        PISTAS DEL CASO " + casoActual + "    ");
		System.out.println("==============================================");
	    if (casoActual == 1) {
	        System.out.println("1. Alguien vio al culpable en el Patio.");
	        System.out.println("2. El culpable NO tiene una coartada confirmada.");
	    } else if (casoActual == 2) {
	        System.out.println("1. El culpable pasó por el Patio durante el incidente.");
	        System.out.println("2. Es una persona cuyo nombre empieza por L.");
	    } else if (casoActual == 3) {
	        System.out.println("1. El sabotaje ocurrió en el Laboratorio.");
	        System.out.println("2. El culpable se marchó con prisa después de entrar (no se quedó recogiendo apuntes).");
	    }
>>>>>>> 3473b99070e2498496c5b5a4a6399336063a5d02
	}

}
