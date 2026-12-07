package com.agencia_atenas.backend;

import com.agencia_atenas.backend.service.UsuarioService;
import java.util.Arrays;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;

public final class CambiarClaveUsuario {
    public static void main(String[] args) {
        var id = new JTextField(15);
        var password = new JPasswordField(15);
        var formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.add(new JLabel("ID del usuario"));
        formulario.add(id);
        formulario.add(new JLabel("Nueva contraseña"));
        formulario.add(password);

        int opcion = JOptionPane.showConfirmDialog(null, formulario,
                "Cambiar contraseña de Agencia Atenas", JOptionPane.OK_CANCEL_OPTION);
        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        char[] clave = password.getPassword();
        password.setText("");
        try {
            long idUsuario = Long.parseLong(id.getText().trim());
            guardar(new SpringApplication(BackendApplication.class), idUsuario, clave);
            JOptionPane.showMessageDialog(null, "Contraseña actualizada para el usuario " + idUsuario);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico válido.");
        } catch (RuntimeException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, ex.getMessage(), "No se pudo cambiar la contraseña",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            Arrays.fill(clave, '\0');
        }
    }
    static void ejecutar(SpringApplication app) {
        var consola = System.console();
        if (consola == null) {
            throw new IllegalStateException("Ejecuta cambiar-clave desde una terminal interactiva.");
        }

        long id = Long.parseLong(consola.readLine("ID del usuario: ").trim());
        char[] clave = consola.readPassword("Nueva contraseña: ");
        if (clave == null) {
            return;
        }
        try {
            guardar(app, id, clave);
            consola.printf("Contraseña actualizada para el usuario %d.%n", id);
        } finally {
            Arrays.fill(clave, '\0');
        }
    }

    private static void guardar(SpringApplication app, long id, char[] clave) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }

        app.setWebApplicationType(WebApplicationType.NONE);
        app.setHeadless(false);
        try (var contexto = app.run("--spring.sql.init.mode=never")) {
            contexto.getBean(UsuarioService.class).cambiarClave(id, new String(clave));
        }
    }
}
