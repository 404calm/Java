import javax.swing.SwingUtilities;

public class App {
    public class AppX {
        public static void main(String[] args) {
            javax.swing.SwingUtilities.invokeLater(() -> {
                new Interfaz().setVisible(true);
            });
        }
    }

}
