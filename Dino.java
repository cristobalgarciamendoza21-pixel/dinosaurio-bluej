public class Dino {
    public int y = 200;
    public int velY = 0;
    public boolean saltando = false;

    public void saltar() {
        if (!saltando) { velY = -15; saltando = true; }
    }

    public void actualizar() {
        if (saltando) {
            velY += 1; y += velY;
            if (y >= 200) { y = 200; saltando = false; }
        }
    }
}