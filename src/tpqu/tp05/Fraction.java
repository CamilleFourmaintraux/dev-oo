package tpqu.tp05;

public class Fraction extends Number{
    private int num;
    private int denom;

    public Fraction(int num, int denom){
        this.num=num;
        this.denom=denom;
    }
    public String toString(){
        return ""+num+"/"+denom;
    }
    public double doubleValue(){
        return (double) num/denom;
    }
    public float floatValue(){
        return (float) num/denom;
    }
    public int intValue(){
        return (int) num/denom;
    }
    public long longValue(){
        return (long) num/denom;
    }
}
