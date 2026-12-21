package vista;

public class consola {
	

	public consola() {
		super();
	}

	@Override
	public String toString() {
		return "consola []";
	}

	public void consolaPrincipal(int opcion) {
		System.out.println("Pulsa 1 para agregar un nuevo usuario");
		System.out.println("Pulsa 2 para actualizar un usuario");
		System.out.println("Pulsa 3 para jugar al Juego del Detective");
		System.out.println("Pulsa 4 para jugar al Juego de las Adivinanzas");
		System.out.println("Pulsa 5 para jugar al Juego de Dichos Españoles");
		System.out.println("Pulsa 6 para acceder a la Zona del Creador");
		}

	public void consolaCreador(int opcion) {
		System.out.println("Pulsa 1 para ver lista de participantes");
		System.out.println("Pulsa 2 para buscar partidipante por id");
		System.out.println("Pulsa 3 el para ver el jugador con más puntos");
		System.out.println("Pulsa 4 para ver la lista de participantes que tienen más de 3000 puntos");
	}

}
