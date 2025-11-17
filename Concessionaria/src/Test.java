
public class Test {
    public static void main(String[] args) {
        float a = -2.5f;
        int[] vett = new int[4];
        vett[2] = (int) a;

        Auto a1 = new Auto("Fiat Multipla", "Verde", 30000.0);
        Auto a2 = new Auto("Fiat Panda", "Rossa", 12000.0);
        Auto a3 = new Auto("Jeep Renegade", "Nera", 50000.0);

        Concessionaria cl = new Concessionaria("AutoCity", 5);

        cl.add(a1);
        cl.add(a2);
        cl.add(a3);

        cl.stampaTutte();
    }
}
