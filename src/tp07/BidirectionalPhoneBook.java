package tp07;
import tdOO.td01.PhoneNumber;
import java.util.HashMap;


public class BidirectionalPhoneBook{
    private HashMap<String,ProPhoneNumber> name2num;
    private HashMap<String,String> num2name;

    public BidirectionalPhoneBook(){
        this.name2num = new HashMap<String,ProPhoneNumber>();
        this.num2name = new HashMap<String,String>();
    }

    public int getNbEntries(){
        return this.name2num.size();
    }

    public boolean alreadyRegistered(String s){
        return this.name2num.containsKey(s) || this.name2num.containsValue(s);
    }

    public boolean add(String name, UniversityDepartment dept, String fourDigits){
        ProPhoneNumber number = new ProPhoneNumber(fourDigits,dept);
        if(alreadyRegistered(name)||alreadyRegistered(number.internToString())){
            return false;
        } else{
            name2num.put(name,number);
            num2name.put(number.internToString(),name);
            return true;
        }
    }

    public ProPhoneNumber getProPhoneNumberFromName(String name){
        return name2num.get(name);
    }
    public String getNameFromFiveDigits(String fiveDigits){
        return num2name.get(fiveDigits); //commentaire
    }


}