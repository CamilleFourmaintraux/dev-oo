package tpqu.tp04;

public class ex3{
    public static void doItAgain() throws MyException {
        throw new MyException();
    }
    public static void processing(){
        System.out.println("tarte");
    }
    public static void example3() {
        try {
            doItAgain();
        } catch (MyException e) {
            processing();
        }
    }
    public static void main(String[] args){
        ex3.example3();
    }
}

