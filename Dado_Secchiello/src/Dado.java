/**/

public class Dado{
    private final int MIN_FACCE = 2;
    private int nFacce;
    private int lancio;

    public Dado(int nFacce){
        if(nFacce < MIN_FACCE){
            this.nFacce = MIN_FACCE;
        }else{
            this.nFacce = nFacce;
        }
        lancio(); //è un metodo lancia il dado in modo casuale
    }
    public int lancio(){
        lancio = (int)(Math.random() * nFacce) + 1; //lancio dado randomico
        return lancio;
    }
    public String toString(){
        String s = "";
        s = "il dado ha " + nFacce + " facce, è uscito: " + lancio;
        return s;
    }
}
