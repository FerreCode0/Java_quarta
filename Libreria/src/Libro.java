public class Libro {
    //titolo, pagine, autore, prezzo, genere, matricola

    //inserisciLibro, ricercaLibro, aggiorna, delete

    private String titolo;
    private int pagine;
    private String autore;
    private float prezzo;
    private String genere;
    private int matricola;

    public Libro(String titolo, int pagine, String autore, float prezzo, String genere, int matricola){
        this.titolo = titolo;
        this.pagine = pagine;
        if(pagine > 0){
            this.pagine = pagine;
        }else{
            this.pagine = 0;
        }
        this.autore = autore;
        this.prezzo = prezzo;
        if(prezzo > 0){
            this.prezzo = prezzo;
        }else{
            this.prezzo = 0;
        }
        this.prezzo = prezzo;
        this.matricola = matricola;
    }
    public String getTitolo(){return titolo;}
    public String setTitolo(String titolo){
        this.titolo = titolo;
    }

}
