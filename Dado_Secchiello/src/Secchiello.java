public class Secchiello {
    private final int DIM = 100;
    private int nDadi;
    private Dado[] dadi; //dichiarazione di un vettore dadi

    public Secchiello(){
        dadi = new Dado[DIM];
        nDadi = 0;
    }
    public void addDado(Dado d){
        if(nDadi < DIM){
            dadi[nDadi] = d;
            nDadi++;
        }
    }
    public int lancia(){
        int tot = 0;
        for(int k = 0; k < nDadi; k++){
            tot = tot + dadi[k].lancio();
            System.out.println(dadi[k].toString());
        }
        return tot;
    }
    public String toString(){
        String s = "";
        for(int k = 0; k < nDadi; k++){
            s = s + dadi[k] + toString() + "\n";
        }
        return s;
    }
}
