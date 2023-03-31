package tpqc.tp03;

/** Classe <strong> Student1 </strong>, pour le tp03 de R2.03 Qualité de développement
caractérisé par 2 attributs : public final DURATION_DEFAULT et private duration
*@author Camille
* @version 31/03/23
*/
//* En cas de réclamation :
//<a href="mailto:camille.fourmaintraux.etu@univ-lille.fr">Email de l'auteur</a>
public class Student2 extends Student1{
    /**
    * classe personne
    */
    public final int DEFAULTDURATION=30; //La durée par défault
    private int duration; //la durée
    /**
    * fin des attributs
    */


    public int getDuration(){//Renvoie le durée
        return this.duration;
    }

    //constructeur
    public Student2(String name, String forename,int duration){ //Crée une instnace de personne
        super(name,forename);
        this.duration=duration;
    }

    //constructeur
    public Student2(String name, String forename){ //Crée une instnace de personne
        super(name,forename);
        this.duration=DEFAULTDURATION;
    }

    @Override
    public String toString(){//Convertit instance en String
        return this.getForename()+" "+this.getName()+"("+this.getDuration()+")";
    }


}