/*La classe rettangolo deve permettere di calcolare Area e Perimetro e di dire se è un quadrato.
Possiede due costruttori uno senza parametri e uno con base e altezza passati come argomenti.*/

public class Rettangolo {
    public double base;
    public double altezza;
    public double area;
    public double perimetro;
    public Rettangolo(){
        this.base = 0;
        this.altezza = 0;
    }
    public double getBase() {
        return base;
    }
    public void setBase(double base){
        if(base >= 0){
            this.base = base;
        }
    }
    public double getAltezza() {
        return altezza;
    }
    public void setAltezza(double altezza){
        if(altezza >= 0){
            this.altezza = altezza;
        }
    }
    public Rettangolo(double base, double altezza){
        if(base >= 0) {
            this.base = base;
        }else{
            this.base = 0;
        }
        if(altezza >= 0){
            this.altezza = altezza;
        }else{
            this.altezza = 0;
        }
    }
    public double getArea(){
        area = base * altezza;
        return area;
    }
    public double getPerimetro(){
        perimetro = (base * 2) + (altezza * 2);
        return perimetro;
    }
    public void isQuadrato(){
        double b = getBase();
        double h = getAltezza();
        if(h == b){
            System.out.println("date le misure è un quadrato");
        }else{
            System.out.println("non è un quadrato");
        }
    }
}
