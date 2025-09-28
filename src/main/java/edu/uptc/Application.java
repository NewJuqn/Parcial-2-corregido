package edu.uptc;

import edu.uptc.GUI.Gui;
import edu.uptc.controlador.Controlador;

public class Application {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Gui gui = new Gui(controlador);
        gui.iniciar();
    }
}
