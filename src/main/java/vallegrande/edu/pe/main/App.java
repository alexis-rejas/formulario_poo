package vallegrande.edu.pe.main;

import vallegrande.edu.pe.view.FormularioView;
import vallegrande.edu.pe.controller.FormularioController;

public class App {
    public static void main(String[] args) {
        FormularioView vista = new FormularioView();
        new FormularioController(vista);
        vista.setVisible(true);
    }
}