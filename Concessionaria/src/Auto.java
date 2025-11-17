
public class Auto {
    private String modello;
    private String colore;
    private double prezzo;
    private final String COLOREPREDEFINITO = "grigio";
    private String[]ColoriPredefiniti = {"rosso", "nero", "arancione", "bianco"};

    public Auto(String modello, String colore, double prezzo){
        this.prezzo = prezzo;
    }
    public void SetPrezzo(float prezzo){
        if(prezzo >= 0){
            this.prezzo = prezzo;
        }
    }
    public
}

