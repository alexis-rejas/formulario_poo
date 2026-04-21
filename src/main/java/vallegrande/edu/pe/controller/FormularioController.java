package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Usuario;
import vallegrande.edu.pe.view.FormularioView;

import javax.swing.*;

public class FormularioController {

    private FormularioView vista;

    public FormularioController(FormularioView vista) {
        this.vista = vista;

        vista.btnEnviar.addActionListener(e -> procesar());
    }

    private void procesar() {
        String nombre = vista.txtNombre.getText();
        String correo = vista.txtCorreo.getText();
        boolean acepta = vista.chkTerminos.isSelected();

        Usuario usuario = new Usuario(nombre, correo, acepta);

        if (nombre.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Completa todos los campos");
        } else if (!acepta) {
            JOptionPane.showMessageDialog(null, "Debes aceptar los términos");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Registro exitoso\nNombre: " + usuario.getNombre() +
                            "\nCorreo: " + usuario.getCorreo());
        }
    }
}