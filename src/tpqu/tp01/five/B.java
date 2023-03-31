package controlpkg2;

public class B {
    private int aNumber = 42;

    public int getANumber(){
        return this.aNumber;
    }

    @Override
    public String toString() {
        return "B [aNumber=" + aNumber + "]";
    }
}
