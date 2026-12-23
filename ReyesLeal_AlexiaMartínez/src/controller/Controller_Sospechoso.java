package controller;

import model.Sospechoso;
import model.Usuario;

public class Controller_Sospechoso {
    private Controller_Puntos controlPuntos = new Controller_Puntos();

    public boolean comprobarAcusacion(Sospechoso acusado, Usuario jugador) {
        boolean ganador;
    	if (acusado.isCulpable()) {
        	ganador = true;
            controlPuntos.sumarVictoria(jugador);
        } else {
            controlPuntos.restarDerrota(jugador);
            ganador =false;
        }
        return ganador;
    }

    public void usarPista(Usuario jugador) {
        controlPuntos.restarPista(jugador);
    }
}
