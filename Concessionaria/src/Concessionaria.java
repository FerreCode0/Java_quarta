
public class Concessionaria {
    String nome;
    Auto[] auto;
    int numAuto;

    public Concessionaria(String n, int dim) {
        nome = n;
        auto = new Auto[dim];
        numAuto = 0;
    }

    public void add(Auto a) {
        if (numAuto < auto.length) {
            auto[numAuto] = a;
            numAuto++;
        } else {
            System.out.println("Concessionaria piena!");
        }
    }

    public void stampaTutte() {
        System.out.println("Concessionaria: " + nome);
        for (int i = 0; i < numAuto; i++) {
            System.out.println("--- Auto " + (i + 1) + " ---");
            auto[i].stampaInfo();
        }
    }
}
