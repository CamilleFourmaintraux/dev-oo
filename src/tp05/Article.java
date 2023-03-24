package tp05;

public class Article{
    private String idRef;
    private String label;
    private final double PURCHASE_PRICE;
    private double salePrice;
    private final double DEFAULT_MARGIN; //BUG AVEC LA CONSTANTE:

    public Article(String idRef, String label, double purchasePrice, double salePrice){
        this.idRef=idRef;
        this.label=label;
        this.PURCHASE_PRICE=purchasePrice;
        this.salePrice=salePrice;
    }

    public Article(String idRef, String label, double purchasePrice){
        this(idRef,label,purchasePrice,purchasePrice*1.2);
    }

    public double getSalePrice(){
        return this.salePrice;
    }

    public void setSalePrice(double newPrice){
        this.salePrice=newPrice;
    }

    public double getPourchasePrice(){
        return this.PURCHASE_PRICE;
    }

    public double getDefaultMargin(){
        return this.DEFAULT_MARGIN;
    }

    public double getMargin(){
        return this.salePrice-this.PURCHASE_PRICE;
    }

    public String toString(){
        return "Article("+this.idRef+":"+this.label+"="+this.PURCHASE_PRICE+"/"+this.salePrice+")";
    }
}