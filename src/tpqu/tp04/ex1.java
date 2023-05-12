package tpqu.tp04;

public class ex1{
    public static void example1() {
        try {
            doIt();
        }
        catch(Exception e){
            System.out.println("pomme");
        }
    }
    public static int doIt() throws Exception {
        throw new Exception();
    }
    public static void main(String[] args){
        ex1.example1();
    }
}