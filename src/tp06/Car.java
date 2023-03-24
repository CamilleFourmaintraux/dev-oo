package tp06;
import java.time.LocalDate;

//Classe publique Car
public class Car{
    private static double temporalDropRate=7;
    private static double mileageDropRate=5;
    private final String BRAND;
    private final LocalDate ONROAD;
    private final double PURCHASE_PRICE;
    private LocalDate onSale;
    private double salePrice;
    private int mileage;
    //Constructeur compeltement spécifié, crée une noivelle instance de Car
    public Car(String brand, LocalDate onRoad, double pPrice, LocalDate onSale, double sPrice, int km){
        this.BRAND=brand;
        this.ONROAD=onRoad;
        this.PURCHASE_PRICE=pPrice;
        this.onSale=onSale;
        this.salePrice=sPrice;
        this.mileage=km;
    }
    //Crée une nouvelle instance de car à partir de moins de paramètres
    public Car(String brand, LocalDate onRoad, double pPrice, int km){
        this(brand,onRoad,pPrice,LocalDate.now(),pPrice,km);
    }
    //Renvoie la marque de la voiture
    public String getBrand(){
        return this.BRAND;
    }
    //Renvoie la date de mise en service de la voiture
    public LocalDate getOnRoad(){
        return this.ONROAD;
    }
    //Renvoie le prix d'achat de la voiture
    public double getPurchasePrice(){
        return this.PURCHASE_PRICE;
    }
    //Renvoie la date de mise en vente de la voiture
    public LocalDate getOnSale(){
        return this.onSale;
    }
    //Modifie la date de mise en vente de la voiture
    public void setOnSale(LocalDate newOnSale){
        this.onSale=newOnSale;
    }
    //Renvoie le kilemétrage de la voiture
    public int getMileage(){
        return this.mileage;
    }
    //Modifie le kilemétrage de la voiture
    public void setMileage(int newMileage){
        this.mileage=newMileage;
    }
    //Renvoie le taux d'estimation à la baisse due à la vielliesse de la voiture
    public static double getTemporalDropRate(){
        return temporalDropRate;
    }
    //Renvoie le taux d'estimation à la baisse due au kilemétrage de la voiture
    public static double getMileageDropRate(){
        return mileageDropRate;
    }
    //Modifie le prix de vente. Peut être entré sans paramètres, dans ce cas sera par défaut 0.
    private void setSalePrice(int newSalePrice){
        this.salePrice=newSalePrice;
    }
    //Version de la méthode setSalePrice sans paramètre. Met par défaut 0.
    private void setSalePrice(){
        setSalePrice(0);
    }
    //Calcule le taux de baisse de prix de la voiture
    public double computeDropRate(){
        return (this.getOnSale-this.getOnRoad)/30*temporalDropRate+(this.mileage/1000)*mileageDropRate;
    }
    //Met le prix de vente à l'estimation du prix
    public void priceEstimation(){
        this.salePrice=this.getPurchasePrice()*(computeDropRate()/100);
    }
    //Renvoie le prix de vente
    public double getSalePrice(){
        return this.salePrice;
    }
    //Convertit cette instance de la voiture en String
    public String toString(){
        return "Car ["+this.getBrand()+"",+this.getOnRoad()+","+this.getMileage()+"km,"+this.getSalePrice()+"euros]"
    }
}