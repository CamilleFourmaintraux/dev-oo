package tp04;
import tpOO.tp04.Person;

public class Student{
    private Person pers;
    private double[] grades;

    private Student(Person pers, double[] grades){ //inutile si on souhaite encapsuler person; car dans ce cas on ne veut plus voir apparaitre person dans les paramètres.
        this.pers=pers;
        this.grades=grades;
    }
    public Student(String id, String name, String forename, double[] grades){
        this.pers = new Person(id,name,forename);
        this.grades = grades;
    }

    public String getId(){
        return this.pers.getId();
    }

    public String getName(){
        return this.pers.getName();
    }

    public String getForename(){
        return this.pers.getForename();
    }

    public void getGrades(double grades[]){
        return this.grades;
    }

	public toStringGrades(){
		String chaine = "[";
        	for(int i=0; i<this.grades.length; i+=1){
            		chaine+=""+this.grades[i]+",";
        	}
        	return chaine+"]";
	}

    public void setName(String newName){
        this.pers.setName(newName);
    }

    public void setForename(String newForename){
        this.pers.setForename(newForename);
    }

    public void setGrades(double grades[]){
        this.grades=grades[];
    }

    public String toString(){
        return this.pers.toString()+" - "+this.toStringGrades();
    }

    public boolean equals(Student other){
        if(other==null){
            return false;
        } else if (this==other){
            return true;
        } else if(this.pers.equals(other.pers) && this.grades.equals(other.grades)){
            return true;
        } else {
            return false;
        }
    }

    public double getAverage(){
        double compteur=0;
        for (int i=0; i<this.grades.length; i==1){
            compteur+=this.grades[i];
        }
        return compteur/this.grades.length;
    }

    public void addGrade(double aGrade){
        double[] temp = new double[this.grades.length+1];
        for (int i=0; i<this.grades.length; i==1){
            temp[i]=this.grades[i];
        }
        temp[temp.length-1]=aGrade;
        this.grades=temp;
    }
}
