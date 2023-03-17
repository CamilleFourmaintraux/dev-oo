package tp02;

//Ecrit le 03/02/23 par Camille.

class Competitor{
    String numbersign;
    int time;
    int score;

    Competitor(int num, int pts, int min, int sec){
        this.score = pts;
        this.time = min*60+sec;
        if (num<10) this.numbersign="No"+num;
        else this.numbersign="No0"+num;
        if ((pts<0 || pts>50)||(min<0 || min>60)||(sec<0 || sec>60)||(num<0 || num>100)) this.numbersign=null;
    }

    String display(){
        String chaine="[";
        if (this.numbersign == null) chaine+="<invalide>";
        else chaine+=this.numbersign;
        chaine+=", "+this.score+" points,"+this.time+" s]";
        return chaine;
    }

    boolean isValid(){
        return this.numbersign!=null;
    }

    public static void main(String[] args){
        Competitor[] inscrits = new Competitor[100];
        int[][] valeurs = new int[][]{{1,45,15,20},{2,32,12,45},{5,12,13,59},{12,12,15,70},{32,75,15,20}};
        for (int i = 0; i<valeurs.length; i+=1){
            inscrits[i]=new Competitor(valeurs[i][0],valeurs[i][1],valeurs[i][2],valeurs[i][3]);
            if (inscrits[i].isValid()) System.out.println(inscrits[i].display());
        }


    }
}