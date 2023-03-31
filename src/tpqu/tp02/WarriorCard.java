package tpqu.tp02;

/** Classe <strong> WarriorCard </strong>, pour le tp02 de R2.03 Qualité de développement
caractérisé par 3 attributs privées : String name, int strength, int agility. Sert à créer des "WarriorCards"
* En cas de réclamation : <a href="mailto:camille.fourmaintraux.etu@univ-lille.fr">Email de l'auteur</a>
* Sinon : <a href="https://www.google.com/url?sa=t&rct=j&q=&esrc=s&source=web&cd=&cad=rja&uact=8&ved=2ahUKEwini5np9ND9AhU1RKQEHeu7BrcQwqsBegQIFRAF&url=https%3A%2F%2Fwww.youtube.com%2Fwatch%3Fv%3DdQw4w9WgXcQ&usg=AOvVaw0aHtehaphMhOCAkCydRLZU">Téléphone et adresse personelle de l'auteur</a>
* <img src="data:image/jpeg;base64,/9j/4AAQSkZJRgABAQAAAQABAAD/4QBYRXhpZgAASUkqAAgAAAACAA4BAgAqAAAAJgAAABIBAwABAAAAAQAAAAAAAABHcm91cCBwZXJzaWFuIGtpdHRlbnMgc2l0dGluZyBvbiBjYXQgdG93ZXL/7QB4UGhvdG9zaG9wIDMuMAA4QklNBAQAAAAAAFscAlAACmFudXJha3BvbmccAngAKkdyb3VwIHBlcnNpYW4ga2l0dGVucyBzaXR0aW5nIG9uIGNhdCB0b3dlchwCbgAYR2V0dHkgSW1hZ2VzL2lTdG9ja3Bob3RvAP/hBS1odHRwOi8vbnMuYWRvYmUuY29tL3hhcC8xLjAvADw/eHBhY2tldCBiZWdpbj0i77u/IiBpZD0iVzVNME1wQ2VoaUh6cmVTek5UY3prYzlkIj8+Cjx4OnhtcG1ldGEgeG1sbnM6eD0iYWRvYmU6bnM6bWV0YS8iPgoJPHJkZjpSREYgeG1sbnM6cmRmPSJodHRwOi8vd3d3LnczLm9yZy8xOTk5LzAyLzIyLXJkZi1zeW50YXgtbnMjIj4KCQk8cmRmOkRlc2NyaXB0aW9uIHJkZjphYm91dD0iIiB4bWxuczpwaG90b3Nob3A9Imh0dHA6Ly9ucy5hZG9iZS5jb20vcGhvdG9zaG9wLzEuMC8iIHhtbG5zOklwdGM0eG1wQ29yZT0iaHR0cDovL2lwdGMub3JnL3N0ZC9JcHRjNHhtcENvcmUvMS4wL3htbG5zLyIgICB4bWxuczpHZXR0eUltYWdlc0dJRlQ9Imh0dHA6Ly94bXAuZ2V0dHlpbWFnZXMuY29tL2dpZnQvMS4wLyIgeG1sbnM6ZGM9Imh0dHA6Ly9wdXJsLm9yZy9kYy9lbGVtZW50cy8xLjEvIiB4bWxuczpwbHVzPSJodHRwOi8vbnMudXNlcGx1cy5vcmcvbGRmL3htcC8xLjAvIiAgeG1sbnM6aXB0Y0V4dD0iaHR0cDovL2lwdGMub3JnL3N0ZC9JcHRjNHhtcEV4dC8yMDA4LTAyLTI5LyIgeG1sbnM6eG1wUmlnaHRzPSJodHRwOi8vbnMuYWRvYmUuY29tL3hhcC8xLjAvcmlnaHRzLyIgcGhvdG9zaG9wOkNyZWRpdD0iR2V0dHkgSW1hZ2VzL2lTdG9ja3Bob3RvIiBHZXR0eUltYWdlc0dJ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" alt="chaton" > 
*@author Camille
* @version 10/03/23
*/
public class WarriorCard{
    private String name; //Le nom de l'individu représenté sur la carte
    private int strength; //Un entier positif représentant sa force
    private int agility; //Un entier positif représentant son agilité

    /** WarriorCard(String nom, int str, int agi)
    *    Crée une carte <em> complètement spécifiée </em>
    *    @param nom instancie this.name
    *    @param str instance this.strength
    *    @param agi instancie this.agility    
    */
    public WarriorCard(String nom, int str, int agi){
        this.name=nom;
        this.strength=str;
        this.agility=agi;
    }

    /**
    * Détermine si la carte guerrier passée en paramètre est équivalente à la carte courante,
    * uniquement basée sur le nom du guerrier représentée sur la carte.
    * @param obj est un autre objet
    * @return boolean en fonction de si l'adresse mémoire de l'objet courant correspond à celle passé en paramètre.
    */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		WarriorCard other = (WarriorCard) obj;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		return true;
	}

    /** Retourne: 0 si les deux guerriers ont une force équivalente;
    * @param other est un autre objet de WarriorCards
    * @return int qui est soit : 
    * <0 si la force du guerrier courant est inférieure à celle de celui passé en paramètre ou 
    * >0 si la force du guerrier courant est supérieure à celle de celui passé en paramètre.
    */
    public int compareStrength(WarriorCard other){
        return this.agility-other.agility;
    }

	/**
    * Retourne: 0 si les deux guerriers ont une agilité équivalente;
    * @param other est un autre objet de WarriorCards
    * @return int qui est
    * <0 si l’agilité du guerrier courant est inférieure à celle de celui passé en paramètre;
    * >0 si l’agilité du guerrier courant est supérieure à celle de celui passé en paramètre.
    */
    public int compareAgility(WarriorCard other){
        return this.agility-other.agility;
    }

    /**
    * Retourne la représentation textuelle d’une carte guerrier, contenant son nom, sa valeur de
    * force et sa valeur d’agilité sous la forme "nom"[S="strength",A="agility"]
    * @return guerrier courant sous forme de String
    */
    public String toString(){
        return this.name+"[S="+this.strength+",A="+this.agility+"]";
    }

    /*Pour utiliser la fuille de style : rajouter l'option "-stylesheetfile" 
    Ici "-stylesheetfile ./doc/tp02/feuillestyle.css" si placé dans dev-oo*/
}
