public class Cactus extends Obstaculo {
    public Cactus(int x) { this.x = x; this.y = 200; }
    public void mover() { x -= 7; if(x < -50) x = 800; }
}