package tp07;

public class Hen extends Poultry{
    protected int identity;
    protected double weight;
    protected static double priceKg=1.5;
    protected static double slaughterThreshold=5;

    public Hen(int identity, double weight){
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