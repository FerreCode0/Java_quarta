public class Temperatura {
    private float gradiC;

    public Temperatura(float gradiC){     //costruttore
        this.gradiC = gradiC;
    }
    public float getGradiC(){
        return this.gradiC;
    }
    public float getGradiF(){
        //F = 32 + ( 9 * C / 5)
        float gradiF = 32 + (9 * this.gradiC / 5);
        return gradiF;
    }
    public void setGradiC(float gradiC){
        this.gradiC = gradiC;
    }

    public void setGradiF(float gradiF){
        this.gradiC = (gradiF - 32) * 5 / 9;
    }

    @Override
    public String toString(){
        String s = "Temperatura : ";
        s = s + this.gradiC + " °C " + this.getGradiF() + " °F ";
        return s;
    }
}
