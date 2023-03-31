package tpqc.tp01;
import controlpkg1.A;
import controlpkg2.B;
import controlpkg2.sspkg.C;
import controlpkg1.D;


class Main {
    public static void main(String[] args) {
        System.out.println("class B -- main()");
        A a = new A("42");
        B b = new B();
        C c = new C(a.getALabel(),b.getANumber());
        D d = new D();
        System.out.println(a.toString()+" - "+b.toString()+" - "+c.toString()+" - "+d.toString());
    }
}