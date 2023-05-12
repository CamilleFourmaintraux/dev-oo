package tpqu.tp04;

public class ex6{
    public static void main(String[] args) {
        int k;
        try {
            k = 100/Integer.parseInt(args[0]);
            System.out.println(""+k+" pommes.");
        }
        catch(ArrayIndexOutOfBoundsException e) {System.err.println("Index " + e);}
        catch(ArithmeticException e) {System.err.println("Arithmetic " + "");}
        catch(RuntimeException e) {System.err.println("Runtime " + e);}
    }
}