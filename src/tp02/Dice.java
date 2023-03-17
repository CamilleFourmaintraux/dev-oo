package tp02;

//Ecrit le 03/02/23 par Camille.
import  java.util.Random;

class Dice{
    final private Random RAND = new Random();
    private int nbrSides;
    private int value;

    public Dice(int nbrSides){
        if (nbrSides<1) nbrSides=1;
        this.nbrSides=nbrSides;
        this.value=RAND.nextInt(nbrSides)+1;
    }

    public void roll(){
        this.value=RAND.nextInt(nbrSides)+1;
    }

    public String toString(){
        return ""+this.nbrSides+"Sides Dice : "+this.value;
    }

    public int getValue(){
        return this.value;
    }

}