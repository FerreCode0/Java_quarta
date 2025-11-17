/*Dichiarare una classe di nome “velocita” che ha come attributo la velocità in km/h (velKmH).
Possiede solo il costruttore senza parametri che inizializza la velocità a 0.
Definire i 4 metodi get e set che restituiscono/impostano la velocità in Km/h o in m/s.*/

public class Velocita {
    private final double CostVel = 3.6;
    private double velKmH;
    public Velocita() {
        this.velKmH = 0;
    }
    public double getVelKmH(){
        return velKmH;
    }
    public double getVelMs() {
        return velKmH / CostVel;
    }
    public void setVelKmH(double velKmH) {
        if (velKmH >= 0) {
           this.velKmH = velKmH;
        }
    }
    public void setVelMs(double velMs) {
        if (velMs >= 0) {
            this.velKmH = velMs * CostVel;
        }
    }
    public String toString(){
        String s = "Velocita -->";
        s += "Km/h = " + this.velKmH + " || m/s = " + this.getVelMs();
        return s;
    }
}

