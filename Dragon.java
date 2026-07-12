public class Dragon extends Obstaculo {
    public Dragon(int x) { this.x = x; this.y = 120; } // Vuela más alto
    public void mover() { x -= 9; if(x < -50) x = 800; } // Es más rápido
}