package tp03;
import java.time.LocalDate;
import java.util.Scanner;

public class UseLocalDate{
    static String dateOfTheDay(){
        LocalDate date = LocalDate.now();
        return ("Today's date is "+date+".");
    }

    static LocalDate inputDate(){
        Scanner keyboard = new Scanner(System.in);
        int an=-1,mois=-1,jour=-1;
        while (an<0){
            System.out.println("Enter a year :");
            an = keyboard.nextInt();
        }
        while (mois<1 || mois>12){
            System.out.println("Enter a month :");
            mois = keyboard.nextInt();
        }
        while (jour<1 || jour>31){
            System.out.println("Enter a day :");
            jour = keyboard.nextInt();
        }
        LocalDate date = LocalDate.of(an,mois,jour);
        return date;
    }

    static String diffDate(){
        // TODO Fix this  
    	//LocalDate date1 = LocalDate.inputDate();
        //LocalDate date2 = LocalDate.inputDate();
    	return null;
    }
    
    public static void main(String[] args){
        //System.out.println(dateOfTheDay());
        System.out.println(inputDate());
    }
}
