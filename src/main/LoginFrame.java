package main;

import Personal.AdministradorSistema;
import javax.swing.*;
import java.awt.*;

/**
 * LoginFrame para el sistema hotelero
 */
public class LoginFrame extends JFrame {

    private JTextField usuarioField;
    private JPasswordField passwordField;
    private JButton btnLogin;
    private AdministradorSistema admS; // Administrador para login

    // Constructor recibe el AdministradorSistema
    public LoginFrame(AdministradorSistema admS) {
        this.admS = admS;

        setTitle("Login Sistema Hotelero");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // Componentes de login
        add(new JLabel("Usuario:"));
        usuarioField = new JTextField();
        add(usuarioField);

        add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        add(passwordField);

        btnLogin = new JButton("Ingresar");
        add(btnLogin);

        JButton btnSalir = new JButton("Salir");
        add(btnSalir);

        // Acciones de botones
        btnLogin.addActionListener(e -> verificarLogin());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    // Método para verificar login
    private void verificarLogin() {
    String usuario = usuarioField.getText();
    String pass = new String(passwordField.getPassword());

    // 🔹 Login Administrador del Sistema
    if (usuario.equals("admin") && pass.equals("admin123")) {
        JOptionPane.showMessageDialog(this, "Bienvenido Administrador del Sistema");
        new HotelApp("SISTEMA").setVisible(true);
        this.dispose();
        return;
    }

    // 🔹 Login Administrador Gerencial
    if (usuario.equals("gerencial") && pass.equals("1234")) {
        JOptionPane.showMessageDialog(this, "Bienvenido Administrador Gerencial");
        new HotelApp("GERENCIAL").setVisible(true);
        this.dispose();
        return;
    }

    // 🔹 Login Recepcionista
    if (usuario.equals("recepcion") && pass.equals("1234")) {
        JOptionPane.showMessageDialog(this, "Bienvenido Recepcionista");
        new HotelApp("RECEPCION").setVisible(true);
        this.dispose();
        return;
    }

    JOptionPane.showMessageDialog(this,
        "Usuario o contraseña incorrectos.",
        "Error", JOptionPane.ERROR_MESSAGE);
}


    // Main para iniciar login
    public static void main(String[] args) {
        AdministradorSistema admS = new AdministradorSistema(
                "Sys", "Admin", "A001", 3500.0, "Noche", "999999999",
                new java.util.Date(), "sys@hotel.com", "Diego", "61291713"
        );

        java.awt.EventQueue.invokeLater(() -> {
            new LoginFrame(admS).setVisible(true);
        });
    }
}
