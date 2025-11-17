public class Test {
        static void main(){
            Rettangolo r;
            r = new Rettangolo();
            r.setAltezza(10);
            r.setBase(10);
            System.out.println("l'area del rettangolo è:" + r.getArea());
            System.out.println("il perimetro è:" + r.getPerimetro());
            r.isQuadrato();  //basta solo richiamare non serve sout
    }

}
