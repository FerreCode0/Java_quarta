public class Main {
    public static void main(String[] args) {
        Telecomando t = new Telecomando();

        t.power();          // accende la TV
        t.canaleSu();       // cambia canale su
        t.setCanale(25);    // imposta canale 25
        t.volumeSu();       // alza il volume
        t.volumeGiu();      // abbassa il volume
        t.muto();           // mette a muto
        t.power();          // spegne la TV
    }
}
