package main;

import ui.LoginFrame;
import utils.DatabaseUtil;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Test database connection
        if (DatabaseUtil.getConnection() != null) {
            System.out.println("Database connected successfully!");
            
            // Launch application
            SwingUtilities.invokeLater(() -> new LoginFrame());
        } else {
            JOptionPane.showMessageDialog(null,
                "Failed to connect to database!\nPlease check your database configuration.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
