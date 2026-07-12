public class palmera extends Obstaculo {
    public palmera(int x) { 
        this.x = x; 
        this.y = 180; // Un poco más alto porque es más grande
    }
    
    public void mover() { 
        x -= 7; 
        if(x < -50) x = 1200; // Lo hacemos reaparecer más lejos para dar variedad
    }
}