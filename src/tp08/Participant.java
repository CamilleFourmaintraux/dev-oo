package tp08;

//Classe de Prarticipants
public class Participant {
    private String name;
    private Participant partner;

    public Participant(String name){
        this.name=name;
    }

    public String getName(){
        return this.name;
    }

    public Participant getPartner(){
        return this.partner;
    }

    public String getPartnerName(){
        return this.partner.getName();
    }

    public String toString(){
        return "["+this.getName()+" -> "+getPartnerName()+"]";
    }

    public boolean isMatched(){
        return !(this.partner==null);   
    }

    public boolean isMatchedWith(Participant p){
        return this.partner.equals(p);
    }

    public boolean matchWith(Participant p){
        if (this.isMatched()||p.isMatched()){
            return false;
        } else {
            this.partner=p;
            p.partner=this;
            return true;
        }
    }

    void BreakOff(){
        this.partner
        this.partner=null;
    }
}