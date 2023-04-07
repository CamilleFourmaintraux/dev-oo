package tp07;

public class Duck extends Poultry{
    protected int identity;
    protected double weight;
    protected static double priceKg=1;
    protected static double slaughterThreshold=3.5;

    public Duck(int identity, double weight){
        super(identity,weight);
    }
    public String toString(){
        return ""+this.getClass()+"["+this.identity+this.weight+"]";
    }
    public void setPriceKg(double newPriceKg){
        this.priceKg=newPriceKg;
    }
    public void setSlaughterThreshold(double newSlaughterThreshold){
        this.slaughterThreshold=newSlaughterThreshold;
    }

}