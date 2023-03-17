package tp04;

public class StudentAbs{
    private Student etu;
    private int nbrAbs;

    StudentAbs(Student etu, int nbrAbs){ //inutile si on souhaite encapsuler person; car dans ce cas on ne veut plus voir apparaitre person dans les paramètres.
        this.etu=etu;
        this.nbrAbs=nbrAbs;
    }

    public String getId(){
        return this.etu.getId();
    }

    public String getName(){
        return this.etu.getName();
    }

    public String getForename(){
        return this.etu.getForename();
    }

    public double[] getGrades(){
        return this.etu.getGrades();
    }

    public Student getStudent(){
        return this.etu;
    }

    public void setName(String newName){
        this.etu.setName(newName);
    }

    public void setForename(String newForename){
        this.etu.setForename(newForename);
    }

    public void setGrades(double grades[]){
        this.etu.setGrades(grades);
    }

    public String toString(){
        return this.etu.toString()+" - Nombre d'absences : "+this.nbrAbs;
    }

    @Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentAbs other = (StudentAbs) obj;
		if (etu == null) {
			if (other.etu != null)
				return false;
		} else if (!etu.equals(other.etu))
			return false;
		if (nbrAbs != other.nbrAbs)
			return false;
		return true;
	}

	public boolean warning(int thesholdAbs, double thresholdAvg){
        return (this.nbrAbs>thesholdAbs && this.etu.getAverage()<thresholdAvg);
    }

    public boolean validation(int thesholdAbs, double thresholdAvg){
        return (this.nbrAbs<thesholdAbs && this.etu.getAverage()>thresholdAvg);
    }


}
