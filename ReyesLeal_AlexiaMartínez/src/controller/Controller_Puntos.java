package controller;

import model.Usuario;

public class Controller_Puntos {
    public void restarPista(Usuario u) {
        u.setPuntos(u.getPuntos() - 10);
    }

    public void restarDerrota(Usuario u) {
        u.setPuntos(u.getPuntos() - 25);
    }

    public void sumarVictoria(Usuario u) {
        u.setPuntos(u.getPuntos() + 30);
    }
}
