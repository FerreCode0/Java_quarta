public class Test {
    static void main(String[] args) {
        Temperatura t1; //dichiarazione
        t1 = new Temperatura(100); //istruzione di istantazione

        System.out.println(t1.toString());
        t1.setGradiF(35);

        System.out.println(t1.toString());
        t1.setGradiF(t1.getGradiF() + 1);

        System.out.println(t1.toString());
    }
}
