import javax.swing.JFrame;

public class VentanaJuego {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("DINO PRIME");
        JuegoPanel juego = new JuegoPanel();
        ventana.add(juego);
        ventana.setSize(800, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
} 