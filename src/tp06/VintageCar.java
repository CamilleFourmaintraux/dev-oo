package tp06;
import java.time.LocalDate;

//Classe publique Car
public class VintageCar extends Car{
    private static double temporalDropRate=0;
    public VintageCar(String brand, LocalDate onRoad, double pPrice, LocalDate onSale, double sPrice, int km){
        super(brand,onRoad,pPrice,onSale,sPrice,km);
    }
    public VintageCar(String brand,LocalDate onRoad,double pPrice,int km){
        this(brand,onRoad,pPrice,LocalDate.now(),pPrice,km);
    }
}