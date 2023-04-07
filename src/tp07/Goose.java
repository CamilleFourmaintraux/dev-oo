package tp07;

public class Goose extends Poultry{
    protected int identity;
    protected double weight;
    protected static double priceKg=4;
    protected static double slaughterThreshold=10;

    public Goose(int identity, double weight){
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