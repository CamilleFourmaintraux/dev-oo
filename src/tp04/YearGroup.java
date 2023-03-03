package tp04;

public class YearGroup{
    private StudentAbs[] promo;
    
    public YearGroup(StudentAbs[] promotion){
        this.promo=promotion;
    }

    public StudentAbs[] getPromotion(){
        return this.promo;
    }

    public void setPromotion(StudentAbs[] promotion){
        this.promo=promotion;
    }

    public void addGrades(double[] aTest){
        for(int i=0; i<aTest.length; i+=1){
            promo[i].getStudent().addGrade(aTest[i]);
        }
    }

    public String toString(){
        String chaine = "";
        for(int i=0; i<this.promo.length; i+=1){
            chaine+=promo[i].toString();
            chaine+="\n";
        }
        return chaine;
    }
    
    public void validation(int thresholdAbs, int thresholdAvg){
        System.out.println("-------------------------------------------------");
        System.out.println("Liste des étudiants ayant obtenu leurs diplômes :");
        System.out.println("-------------------------------------------------");
        for(int i=0; i<this.promo.length; i+=1){
            if (promo[i].validation(thresholdAbs, thresholdAvg)){
                System.out.println(" - "+promo[i].toString());
            }
        }
        System.out.println("-------------------------------------------------");
    }

    public static void main(String[] args){ //(String id, String name, String forename, double[] grades)
        Student etu1 = new Student("01","FOURMAINTRAUX","Camille",new double[]{20.0,17.2,20.0,18.5,14.0,16.8});//Pures coincidences dans le choix du nom et des notes.
        Student etu2 = new Student("02","MAGNETOI","Alisalezaisizasis",new double[]{2.0,7.0,12.5,8.0,4.0,6.0});
        Student etu3 = new Student("03","DE_LETTORACH","Jeanne-Corinne",new double[]{20.0,17.0,20.0,18.0,14.0,16.0});
        Student etu4 = new Student("03","DE_LETTORACH","Jeanne-Corinne",new double[]{20.0,17.0,20.0,18.0,14.0,16.0});
        StudentAbs etu1Abs = new StudentAbs(etu1,0);
        StudentAbs etu2Abs = new StudentAbs(etu2,420);
        StudentAbs etu3Abs = new StudentAbs(etu3,7);
        StudentAbs[] etudiants = new StudentAbs[]{etu1Abs,etu2Abs,etu3Abs};
        YearGroup promotion = new YearGroup(etudiants);
        System.out.println(promotion.toString());
        promotion.addGrades(new double[]{15.5,11.1,13.7});
        System.out.println(promotion.toString());
        System.out.println(etu1.getAverage());
        System.out.println(etu2.getAverage());
        System.out.println(etu3.equals(etu4)); //false alors que devrait etre true, mon equals marche pas :/
        System.out.println(etu1Abs.warning(5,10.0));
        System.out.println(etu2Abs.warning(5,10.0));
        promotion.validation(8,12);
    }
}
