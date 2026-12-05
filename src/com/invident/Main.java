package com.invident;

import com.invident.ui.DashboardUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DashboardUI pencere = new DashboardUI();
            pencere.setVisible(true);
        });
    }
}