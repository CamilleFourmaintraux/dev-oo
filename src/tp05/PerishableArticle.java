package tp05;
import java.time.LocalDate;

public class PerishableArticle extends Article{
    private LocalDate deadline;

    public PerishableArticle(String idRef, String label, double pA, double pV, LocalDate dl){
        super(idRef,label,pA,pV);
        this.deadline=dl;
    }
    PerishableArticle(String idRef, String label, double pA, LocalDate dl){
        this(idRef,label,pA,pA*1.2,dl);
    }
    PerishableArticle(String idRef, String label, double pA, double pV){
        this(idRef,label,pA,pV,LocalDate.now()+10);
    }
    PerishableArticle(String idRef, String label, double pA){
        this(idRef,label,pA,pA*1.2,LocalDate.now()+10);
    }

}//this.dealine=LocalDate.now()+10;