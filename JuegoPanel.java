import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class JuegoPanel extends JPanel implements Runnable {
    private Thread gameThread;
    private Dino dino = new Dino();
    private ArrayList<Obstaculo> obstaculos = new ArrayList<>();
    private boolean gameOver = false;

    private Image dinoImg = new ImageIcon("dino.png").getImage();
    private Image cImg = new ImageIcon("cactus.png").getImage();
    private Image cgImg = new ImageIcon("palmera.png").getImage();
    private Image dImg = new ImageIcon("dragon.png").getImage();
    private Image fImg = new ImageIcon("fondo.png").getImage();

    public JuegoPanel() {
        setDoubleBuffered(true); 
        obstaculos.add(new Cactus(800));
        obstaculos.add(new palmera(1300));
        obstaculos.add(new Dragon(1800));
        
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
     public void keyPressed(KeyEvent e) { 
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (gameOver) {
                reiniciarJuego(); 
            } else {
                dino.saltar();
            }
        }
       }
        });

        // Inicializar y arrancar el Hilo 1
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() { // Este es el Hilo 1: Lógica y Fisicas
        while (true) {
            if (!gameOver) {
                dino.actualizar();
                for(Obstaculo o : obstaculos) {
                    o.mover();
                    // Colisión
                    if (new Rectangle(50, dino.y, 50, 50).intersects(new Rectangle(o.x, o.y, 40, 40))) 
                        gameOver = true;
                }
            }
            
            repaint(); 
            
            try {
                Thread.sleep(16); // Control de velocidad (aprox 60 FPS)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) { // Hilo 2: Renderizado 
        super.paintComponent(g);
        g.drawImage(fImg, 0, 0, getWidth(), getHeight(), this);
        g.drawImage(dinoImg, 50, dino.y, 60, 60, this);
        
        for(Obstaculo o : obstaculos) {
            if(o instanceof Cactus) g.drawImage(cImg, o.x, o.y, 40, 50, this);
            else if(o instanceof palmera) g.drawImage(cgImg, o.x, o.y, 60, 80, this);
            else if(o instanceof Dragon) g.drawImage(dImg, o.x, o.y, 60, 60, this);
        }
        
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 250, 150);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Presiona ESPACIO para reiniciar", 260, 200);
        }
    }
    
    private void reiniciarJuego() {
      gameOver = false;
      dino.y = 200;
      dino.velY = 0;
      dino.saltando = false;
    
      // Reposicionamos los obstáculos para que vuelvan a su lugar original
      obstaculos.clear(); // Limpiamos la lista
      obstaculos.add(new Cactus(800));
      obstaculos.add(new palmera(1300));
      obstaculos.add(new Dragon(1800));  
      }
}