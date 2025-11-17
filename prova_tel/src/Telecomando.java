public class Telecomando {
    // Attributi privati
    private int canale;
    private boolean acceso;
    private int volume;
    private final int VOLUME_MAX = 100;
    private final int CANALE_MAX = 50;

    // Costruttore
    public Telecomando() {
        this.acceso = false;
        this.canale = 1;
        this.volume = 10;
    }

    // Metodo per accendere/spegnere la TV
    public void power() {
        acceso = !acceso; // inverte lo stato
        if (acceso) {
            System.out.println("Televisione accesa.");
        } else {
            System.out.println("Televisione spenta.");
        }
    }

    // Metodo per cambiare canale su
    public void canaleSu() {
        if (acceso) {
            if (canale < CANALE_MAX) {
                canale++;
            } else {
                canale = 1; // ritorna al primo canale
            }
            System.out.println("Canale attuale: " + canale);
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }

    // Metodo per cambiare canale giù
    public void canaleGiu() {
        if (acceso) {
            if (canale > 1) {
                canale--;
            } else {
                canale = CANALE_MAX; // ritorna all'ultimo canale
            }
            System.out.println("Canale attuale: " + canale);
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }

    // Metodo per impostare un canale specifico
    public void setCanale(int nuovoCanale) {
        if (acceso) {
            if (nuovoCanale >= 1 && nuovoCanale <= CANALE_MAX) {
                canale = nuovoCanale;
                System.out.println("Canale impostato su: " + canale);
            } else {
                System.out.println("Canale inesistente!");
            }
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }

    // Metodo per alzare il volume
    public void volumeSu() {
        if (acceso) {
            if (volume < VOLUME_MAX) {
                volume++;
            }
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }

    // Metodo per abbassare il volume
    public void volumeGiu() {
        if (acceso) {
            if (volume > 0) {
                volume--;
            }
            System.out.println("Volume: " + volume);
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }

    // Metodo per mettere a muto
    public void muto() {
        if (acceso) {
            volume = 0;
            System.out.println("Volume muto.");
        } else {
            System.out.println("Accendi prima la TV!");
        }
    }
}
