package controlpkg1;

public class A {
    private String aLabel;

    public A(String aLabel) {
        this.aLabel = aLabel;
    }

    public String getALabel(){
        return this.aLabel;
    }
    @Override
    public String toString() {
        return "A [aLabel=" + aLabel + "]";
    }
}
