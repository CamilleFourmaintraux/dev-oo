package tpqu.tp04;

public class Competitor{
    
    private final int id;
    private final String NAME;
    private Country nationality;
    private Team team;

    private static int compteur=0;

    public Competitor(String nom,Country nationality,Team team){
        this.id=Competitor.compteur;
        Competitor.compteur++;
        this.NAME=nom;
        this.nationality=nationality;
        this.team=team;
    }

    public int getID(){
        return this.id;
    }

    public String getNAME(){
        return this.NAME;
    }

    public Country getNationality(){
        return this.nationality;
    }

    public Team getTeam(){
        return this.team;
    }

    public String toString(){
        return ""+this.id+"-"+this.NAME+"("+this.nationality+") -> "+this.team;
    }

    public boolean isFrom(Country country){
        return this.nationality.equals(country);
    }

    public boolean isFrom(Team team){
        return this.team.equals(team);
    }

    public boolean equals(Object o){
        if (this==o){return true;}
        if(o==null){return false;}
        if(this.getClass()!=o.getClass()){return false;}
        Competitor c = (Competitor) o;
        if(c.NAME==null && this.NAME!=null){return false;}
        if(c.NAME!=null && this.NAME==null){return false;}
        if(c.NAME!=this.NAME){return  false;}
        if(this.id!=c.id){return false;}
        return true;
    }

    public static void resetCpt(){
        Competitor.compteur=0;
    }

}