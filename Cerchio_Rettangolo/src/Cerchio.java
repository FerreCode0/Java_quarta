public class Cerchio {
    public double raggio ;
    public double area;
    public  double perimetro;
    public Cerchio(){
        this.raggio = 0;
    }
    public Cerchio(double raggio){   //questo è il cotruttore
        if(raggio < 0){
            this.raggio = 0;
        }else {
            this.raggio = raggio;
        }
    }
    public double getRaggio() {
        return raggio;
    }
    public void setRaggio(double raggio) {
        if(raggio >= 0){
            this.raggio = raggio;  //se ricevo un valore scorretto lascio il valore precedente
        }
    }

    public double getArea() {
        area = 3.14 * raggio * raggio;
        return area;
    }
    public double getPerimetro(){
        perimetro = 2 * 3.14 * raggio;
        return perimetro;
    }
}