package tpqu.tp04;
import tpQU.tp04.LocalKeyboard;

public class ex21{
    public static int[] tab = {17, 12, 15, 38, 29, 157, 89, -22, 0, 5};
    public static int division(int index, int divisor) {
        return tab[index]/divisor;
    }
    public static void statement() {
        int x, y;
        try{
            x = LocalKeyboard.readInt("Write the index of the integer to divide: ");
            y = LocalKeyboard.readInt("Write the divisor: ");
        }
        catch(KeyboardExeption key){System.out.println("Erreur de clavier !");}
        catch(Exception e){
            System.out.println("Erreur !");
            x=8;
            y=2;
        }
        System.out.println("The result is: " + division(x,y));
    }
    public static void main(String[] args){
        ex21.statement();
    }
}