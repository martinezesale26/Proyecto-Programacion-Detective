package controller;

import model.Sospechoso;
import model.Usuario;

public class Controller_Sospechoso {
    private Controller_Puntos controlPuntos = new Controller_Puntos();

    public boolean comprobarAcusacion(Sospechoso acusado, Usuario jugador) {
        if (acusado != null && acusado.isCulpable()) {
            controlPuntos.sumarVictoria(jugador);
            return true;
        } else {
            controlPuntos.restarDerrota(jugador);
            return false;
        }
    }

    public void usarPista(Usuario jugador) {
        controlPuntos.restarPista(jugador);
    }
}
