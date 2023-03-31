package tp03;
import java.time.LocalDate;
import java.util.Scanner;

/**
* test des dates locales
*/
public class UseLocalDate{ //classe
/**
* Utilisation de local dates
*/
    static String dateOfTheDay(){//méthode
        final LocalDate TODAY = LocalDate.now();
        return ("Today's date is "+TODAY+".");
    }

    static LocalDate inputDate(){//méthode
        final Scanner KEYBOARD = new Scanner(System.in);
        int an=-1
        int mois=-1
        int jour=-1;
        while (an<0){
            System.out.println("Enter a year :");
            an = KEYBOARD.nextInt();
        }
        while (mois<1 || mois>12){
            System.out.println("Enter a month :");
            mois = KEYBOARD.nextInt();
        }
        while (jour<1 || jour>31){
            System.out.println("Enter a day :");
            jour = KEYBOARD.nextInt();
        }
        LocalDate date = LocalDate.of(an,mois,jour);
        return date;
    }

    static String diffDate(){//méthode
        // TODO Fix this  
    	//LocalDate date1 = LocalDate.inputDate();
        //LocalDate date2 = LocalDate.inputDate();
    	return null;
    }
    
    public static void mainBoucle(String[] args){//boucle
        //System.out.println(dateOfTheDay());
        System.out.println(inputDate());
    }
}
