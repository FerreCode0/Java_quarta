public class Test {
    public static void main(){
        Telecomando t;
        t = new Telecomando();
        t.accessoOnOff();
        t.canaleGiu();
        t.canaleSu();
        t.canaleSu();
        t.volumeSu();
        System.out.println(t); //automaticamente invocato il toString(anche se non c'è scritto)
    }
}