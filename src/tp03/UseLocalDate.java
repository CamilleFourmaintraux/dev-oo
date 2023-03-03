package tp03;
import java.time.LocalDate;
//import java.util.Keyboard;

public class UseLocalDate{
    //static LocalDate 	of(int year, int month, int dayOfMonth)
    //Obtains an instance of LocalDate from a year, month and day.

    public static String dateOfTheDay(){
        return "Today's date is " + LocalDate.now();
    }

    /*public static LocalDate inputDay(){
        int year;
        int month;
        int day;
        do{
            year = Keyboard.readInt();
        }while(year<0);
        return LocalDate.of(year,month,day);
    }*/
    /*
    public static LocalDate date = now();
    static String dateOfTheDay(){
        return "On est le" + date.getDayOfMonth();
    }*/
    public static void main(String[] args){
        //System.out.println(dateOfTheDay());
        UseLocalDate test = new UseLocalDate();
        //System.out.println(test.inputDay()); 
    }
}