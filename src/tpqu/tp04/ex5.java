package tpqu.tp04;

public class ex5{
    public static void example5() {
        try{
            doItFinally();
        }
        catch(RuntimeException e){
            System.out.println("pommier");
        }
    }
    public static int doItFinally() throws RuntimeException{
        throw new RuntimeException();
    }
    public static void main(String[] args){
        ex5.example5();
    }
}