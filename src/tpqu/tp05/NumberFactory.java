package tpqu.tp05;

public class NumberFactory {
    public Number number(int n){
        return new Integer(n);
    }
    public Number number(double n){
        return new Double(n);
    }
    public Number number(String s){
        return new Double(s);
    }
    public Number number(long n){
        return new Long(n);
    }
    public Number number(float n){
        return new Float(n);
    }
    public Number number(int n1, int n2){
        return new Fraction(n1,n2);
    }

    
}
