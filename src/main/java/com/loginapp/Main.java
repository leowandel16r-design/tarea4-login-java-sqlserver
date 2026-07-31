package com.loginapp;

import com.loginapp.forms.FormLogin;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Estilo visual nativo del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(() -> {
            FormLogin login = new FormLogin();
            login.setVisible(true);
        });
    }
}
