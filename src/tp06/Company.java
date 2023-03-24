package tp06;
import java.time.LocalDate;
import java.util.ArrayList;

//Classe puvbique représentant une compagnie.
public class Company{
    //Liste d'employés
    private ArrayList<Employee> staff=new ArrayList<Employee>();
    public void addEmployee(Employee newStaffMember){
        this.staff.add(newStaffMember);
    }
    //Retire l'employé en paramètre de la compagnie
    public void supprEmployee(Employee newStaffMember){
        this.staff.remove(newStaffMember);
    }
    //Retire un employé de la compagnie en fonction de l'index correspodnant passé en paramètre.
    public void supprEmployee(int index){
        this.staff.remove(index);
    }
    //Convertit l'isntance company en String
    public String toString(){
        String chaine="Display of the company: \n";
        for(int i=0; i<staff.size(); i+=1){
            chaine+=staff.get(i).toString();
            chaine+=",\n";
        }
        return chaine;
    }


    //Renvoie le nombre d'employés
    public int getNbEmployee(){
        return this.staff.size();
    }

    //Renvoie le nombre d'ouvrier
    public int getNbWorker(){
        int cpt=0;
        for(int i=0; i<staff.size(); i+=1){
            if (staff.get(i).getTitle()=="Worker"){ //TEMP A voir
                cpt+=1;
            }
        }
        return cpt;
    }

    //Renvoie le nombre de commerciaux
    public int getNbSalesPerson(){
        int cpt=0;
        for(int i=0; i<staff.size(); i+=1){
            if (this.staff.get(i).getTitle()=="Worker"){ //TEMP A voir
                cpt+=1;
            }
        }
        return cpt;
    }


    //Vire tous les employés engagé avant une certaine date passé en paramètres.
    public void firing(LocalDate fatefulDate){
        /*for(int i=0; i<staff.size(); i+=1){
            if (this.staff.get(i).getHiringDate().isAfter(fatefulDate)){ //TEMP A voir
                this.staff.remove(i);
            }
        }*/
    }

    //Vire tous les salariés n'ayant pas attaint leurs quotas
    public void firing(){
        /*for(int i=0; i<staff.size(); i+=1){
            if (!this.staff.get(i).objectiveAchieved()){ //TEMP A voir
                this.staff.remove(i);
            }
        }*/
    }

}
