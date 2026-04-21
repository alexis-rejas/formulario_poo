package vallegrande.edu.pe.view;

import javax.swing.*;

public class FormularioView extends JFrame {

    public JTextField txtNombre;
    public JTextField txtCorreo;
    public JCheckBox chkTerminos;
    public JButton btnEnviar;

    public FormularioView() {
        setTitle("Formulario");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 100, 25);
        panel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 30, 200, 25);
        panel.add(txtNombre);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(30, 70, 100, 25);
        panel.add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(130, 70, 200, 25);
        panel.add(txtCorreo);

        chkTerminos = new JCheckBox("Aceptar términos");
        chkTerminos.setBounds(130, 110, 200, 25);
        panel.add(chkTerminos);

        btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(130, 150, 100, 30);
        panel.add(btnEnviar);

        add(panel);
    }
}