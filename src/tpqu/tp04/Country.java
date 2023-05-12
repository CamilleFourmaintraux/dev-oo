package tpqu.tp04;

public enum Country{
    FRANCE("FR"),GERMANY("GE"),RUSSIA("RS"),SWEDEN("SE"),AUSTRIA("AT"),ITALY("IT");

    private String nomCourt;

    private Country(String nomCourt){
        this.nomCourt=nomCourt;
    }

    public String getNomCourt(){
        return this.nomCourt;
    }
}