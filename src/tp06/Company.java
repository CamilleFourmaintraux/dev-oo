package tp06;
import java.time.LocalDate;
import java.util.ArrayList;

public class Company{
    private ArrayList<Employee> staff=new ArrayList<Employee>();
    public void addEmployee(Employee newStaffMember){
        this.staff.add(newStaffMember);
    }
    public void supprEmployee(Employee newStaffMember){
        this.staff.remove(newStaffMember);
    }
    public void supprEmployee(int index){
        this.staff.remove(index);
    }
    public String toString(){
        String chaine="Display of the company: \n";
        for(int i=0; i<staff.size(); i+=1){
            chaine+=staff.get(i).toString();
            chaine+=",\n";
        }
        return chaine;
    }
    public int getNbEmployee(){
        return this.staff.size();
    }

    public int getNbWorker(){
        int cpt=0;
        for(int i=0; i<staff.size(); i+=1){
            if (staff.get(i).getTitle()=="Worker"){ //TEMP A voir
                cpt+=1;
            }
        }
        return cpt;
    }
    public int getNbSalesPerson(){
        int cpt=0;
        for(int i=0; i<staff.size(); i+=1){
            if (this.staff.get(i).getTitle()=="Worker"){ //TEMP A voir
                cpt+=1;
            }
        }
        return cpt;
    }
    public void firing(LocalDate fatefulDate){
        for(int i=0; i<staff.size(); i+=1){
            if (this.staff.get(i).getHiringDate().isAfter(fatefulDate)){ //TEMP A voir
                this.staff.remove(i);
            }
        }
    }

    public void firing(){
        for(int i=0; i<staff.size(); i+=1){
            if (!this.staff.get(i).objectiveAchieved()){ //TEMP A voir
                this.staff.remove(i);
            }
        }
    }

}
