public class Mostro {
    //priorita o attributi
    private final int MAXVITA = 100;
    private final int MINVITA = 20;
    private final int MAXFORZA = 10;
    private final int MINFORZA = 5;
    private final int VITADEFAULT = 50;
    private final int FORZADEFAULT = 7;
    private final int PERDITA = 10;
    //private sono l'equivalente delle variabili locali, si posso utilizzare solo dentro le parentesi graffe
    //public invece sono l'equivalente delle variabili globali

    public String nome;
    public int vita;
    public int forza;

    //overloading del costruttore per default
    public Mostro(String nome, int vita, int forza) {
        this.nome = nome;
        if (vita > MINVITA && vita < MAXVITA) {
            this.vita = vita;
        } else {
            this.vita = VITADEFAULT;
        }

        if (forza > MINFORZA && forza < MAXFORZA) {
            this.forza = forza;
        } else {
            this.forza = FORZADEFAULT;
        }
    }
    //il metodo costruttore ha lo stesso nome della classe. viene invocato con il new
    //deve essere public e restituire un oggetto della classe
    public Mostro(String nome){
        this.nome = nome;
        this.vita = (int)(Math.random() * (MAXVITA - MINVITA + 1));  //restituisce un valore casuale tra 0 e 1
        this.forza = (int)(Math.random() * (MAXFORZA - MINFORZA + 1));

    }

    //get
    public String getNome() {
        return this.nome;
    }

    public int getVita() {
        return this.vita;
    }

    public int getForza() {
        return this.forza;
    }

    //set
    void setVita(int vita) {
        if (vita >= MINVITA && vita <= MAXVITA) {
            this.vita = vita;  //this è il riferimento all'oogetto su cui viene invocato il metodo
        } else  //se vita < MINVITA || vita > MAXVITA
            if (vita < MINVITA) {
                this.vita = MINVITA;
            } else {   //siamo a vita > MAXVITA
                this.vita = MAXVITA;
            }
    }

    public void setForza(int forza) {
        if (forza >= MINFORZA && forza <= MAXFORZA) {
            this.forza = forza;
        } else if (forza < MINFORZA) {
            this.forza = MINFORZA;
        } else {
            this.forza = MAXFORZA;
        }
    }
    //overiading del metodo toString(), restituisce una stringa
    public String toString(){
        String s = "";
        //s = s + 4 + 1;                //+ è polimorfo, se c'è una stringa si da priorita e in questo caso dentro stringa viene inserito 4 e 1
        s = s + nome + "\nvita = " + vita + "\n" + "forza = " + forza;
        return s;
        //overiding sovrascrive un metodo ereditato mantenendo ereditato mantenendo la stessa firma (firma = nome + parametri)
        //overiding deve essere publico, restituire il nome della classe
    }
    private int lanciaDado(){
        int lancio = (int)(Math.random() * 6 + 1);

        return lancio;
    }
    public void gioca(Mostro avversario){
        int nBattaglia = 1;
        while(this.vita > 0 && avversario.vita > 0){
            System.out.println("/n/n" + "inizio della battaglia numero" + nBattaglia + ":");

            int lancioM = lanciaDado();
            int lancioM2 = lanciaDado();

            if (lancioM > lancioM2) {
                System.out.println("\t" + this.nome + " ha vinto lo scontro");
                System.out.println("\t" + avversario.nome + " ha perso " + PERDITA + " di vita");
                avversario.setVita(avversario.vita - PERDITA);
                System.out.println("\tLa vita del mostro " + this.nome + " è " + this.vita +
                        ", quella di " + avversario.nome + " è " + avversario.vita);
            } else if (lancioM < lancioM2) {
                System.out.println("\t" + avversario.nome + " ha vinto lo scontro");
                System.out.println("\t" + this.nome + " ha perso " + PERDITA + " di vita");
                this.setVita(this.vita - PERDITA);
                System.out.println("\tLa vita del mostro " + this.nome + " è " + this.vita +
                        ", quella di " + avversario.nome + " è " + avversario.vita);
            } else {
                System.out.println("\tLo scontro è terminato in pareggio, NESSUNO perde punti vita");
            }
            nBattaglia ++;
        }

        if(this.vita > 0){
            System.out.println("\n\n" + this.nome + " ha vinto la battaglia");
        }else{
            System.out.println("\n\n" + avversario.nome + " ha vinto la battaglia");
}
}
}//ultima

