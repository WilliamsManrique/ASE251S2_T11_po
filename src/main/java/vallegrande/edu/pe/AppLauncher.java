package vallegrande.edu.pe;

import vallegrande.edu.pe.view.FrmProducto;
import javax.swing.*;

public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // CORRECCIÓN: Usar UIManager.getSystemLookAndFeelClassName()
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            FrmProducto frame = new FrmProducto();
            frame.setVisible(true);
        });
    }
}