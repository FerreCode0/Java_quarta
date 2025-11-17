public class Test {
    static void main() {
        Cerchio c;
        c = new Cerchio();
        c.setRaggio(5);
        System.out.println("area = " + c.getArea());
        System.out.println("perimetro " + c.getPerimetro());
    }
}