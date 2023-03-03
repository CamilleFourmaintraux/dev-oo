package tp04;
//import tpOO.tp04.PendingCase;


public class Person{
    private String id;
    private String name;
    private String forename;

    public Person(String id, String name, String forename){
        this.id=id;
        this.name=name;
        this.forename=forename;
    }

    public String getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getForename(){
        return this.forename;
    }

    public void setName(String newName){
        this.name=newName;
    }

    public void setForename(String newForename){
        this.name=newForename;
    }

    public String toString(){
        return this.id+" - "+this.name+" "+this.forename;
    }

    public boolean equals(Person other){
        if(other==null){
            return false;
        } else if (this==other){
            return true;
        } else if(this.id.equals(other.id)){
            return true;
        } else {
            return false;
        }
    }
}
