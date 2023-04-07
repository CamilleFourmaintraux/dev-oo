package tpqc.tp03;

/** Classe <strong> Person </strong>, pour le tp03 de R2.03 Qualité de développement
caractérisé par 2 attributs privées : String name, String forename
*@author Camille
* @version 31/03/23
*/
//* En cas de réclamation :
//<a href="mailto:camille.fourmaintraux.etu@univ-lille.fr">Email de l'auteur</a>
public abstract class Person{
    /**
    * classe personne
    */
    private String name; //Le nom de l'individu
    private String forename; //le prénom de famille de l'individu
    /**
    * fin des attributs
    */

    //méthode
    public Person(String name, String forename){ //Crée une instnace de personne
        this.name=name;
        this.forename=forename;
    }
    //méthode
    public String getName(){ //Renvoie le nom de la personne
        return this.name;
    }
    //méthode
    public String getForename(){ // Renvoie le prénom de la personne
        return this.forename;
    }
    //méthode
    @Override
    public String toString(){ //COnvertit l'instane personne en String
        return this.forename+this.name;
    }
}