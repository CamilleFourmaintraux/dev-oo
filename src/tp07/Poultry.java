package tp07;

public abstract class Poultry{
    protected int identity;
    protected double weight;
    protected static double priceKg;
    protected static double slaughterThreshold;

    protected Poultry(int identity,double weight){
        this.identity=identity;
        this.weight=weight;
    }

    public int getIdentity(){
        return this.identity;
    }
    public void setIdentity(int newId){
        this.identity=newId;
    }
    public double getWeight(){
        return this.weight;
    }
    public void setWeight(double newWeight){
        this.weight=newWeight;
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