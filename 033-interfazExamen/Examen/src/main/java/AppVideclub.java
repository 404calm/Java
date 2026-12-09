import javax.swing.SwingUtilities;

public class AppVideclub {
        public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
