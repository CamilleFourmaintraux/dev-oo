package tpqu.tp04;

public class ex2{
    public static void example2() {
        try{
            throw new MyException();
        }
        catch(Exception e){
            System.out.println("compote");
        }

    }
    public static void main(String[] args){
        ex2.example2();
    }
}
