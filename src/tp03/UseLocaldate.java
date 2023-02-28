package tp03;
import java.time.LocalDate;

class UseLocalDate{
    public static LocalDate date = date.now();
    static String dateOfTheDay(){
        return "On est le" + date.getDayOfMonth();
    }
    public static void main(String[] args){
        System.out.println(dateOfTheDay());
    }
}