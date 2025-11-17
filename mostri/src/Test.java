public class Test {
    public static void main(String[] args) {
        Mostro m;// dichiarazione
        m = new Mostro( "gabriele", -12, 80); //alla variabile m viene assegnata un'area di memoria che contiene in contenuto(istantazione)
        System.out.println(m.getNome());
        System.out.println(m.getVita());//"nome" e un attributo/propieta all'interno di mostro.java
        System.out.println(m.getForza());

        m.setVita(-12);
        m.setForza(44);
        System.out.println(m.getVita());  //testo il set inserito
        System.out.println(m.getForza());
        System.out.println(m.toString());  //biosgna fare l'overeading

        Mostro n;
        n = new Mostro("caste");
        System.out.println(n.toString());
        n.setForza(n.getForza() + 1);
        System.out.println(n.toString());

        n.gioca(m);

    }
}

/* tutto il codice va scritto all'interno delle graffe*/

//lo stato di un'oggetto e l'insieme dei valori dei suoi attributi, lo stato èuo cambiare

//toString esiste gia se non vado a ridefinirlo tra parentesi overading, mi restituisce la classe di indirizzo