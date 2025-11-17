public class Telecomando {
    private int canale;
    private int volume;
    private boolean accesso;
    private boolean muto;
    private final int VOLUME_MAX = 100;
    private final int VOLUME_MIN = 0;
    private final int CANALE_MAX = 999;
    private final int CANALE_MIN = 1;

    public Telecomando(){
        accesso=false;
        muto=false;
        canale=CANALE_MIN;
        volume=VOLUME_MAX/2;
    }

    public void canaleSu(){
        if(accesso) {
            canale++;
            if(canale > CANALE_MAX){
                canale = CANALE_MIN;
            }
        }
    }

    public void canaleGiu(){
        if(accesso) {
            canale--;
            if (canale < CANALE_MIN) {
                canale = CANALE_MAX;
            }
        }
    }

    public void accessoOnOff(){
        accesso = !accesso;
    }

    public void mutoOnOff(){
        if(accesso){
            muto= !muto;
        }
    }

    public void volumeSu(){
        if(accesso) {
            volume++;
            if (volume > VOLUME_MAX) {
                volume = VOLUME_MAX;
            }
        }
    }

    public void volumeGiu(){
        if(accesso) {
            volume--;
            if (volume < VOLUME_MIN) {
                volume = VOLUME_MIN;
            }
        }
    }

    public void setCanale(int canale){
        if(canale >= CANALE_MIN && canale <= CANALE_MAX){
            this.canale=canale;
        }
    }


    public String toString(){
        if(accesso) {
            String s = "";
            s = "tv: " + this.accesso + "\nmuto: " + this.muto + "\nvolume :" + this.volume + "\ncanale: " + this.canale;
            return s;
        }else{
            return "TV SPENTA";
        }
    }
}