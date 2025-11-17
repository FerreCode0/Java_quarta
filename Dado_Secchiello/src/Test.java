public class Test {
    static void main(String[] args) {  //Comando: psvma
        Dado d1;
        d1 = new Dado(6);

        //for(int k = 0; k < 5; k++){
            //d1.lancio();
            //System.out.println(d1.toString());
        //}
        Secchiello s1;
        s1 = new Secchiello();
        s1.addDado(d1);
        s1.addDado(d1);
        s1.lancia();
    }
}
