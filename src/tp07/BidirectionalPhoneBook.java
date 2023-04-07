package tp07;
import tdOO.td01.PhoneNumber;

public class ProPhoneNumber{
    private Map<String,ProPhoneNumber> name2num;
    private Map<String,String> num2name;

    public BidirectionalPhoneBook(){
        this.name2num = new HashMap<String,ProPhoneNumber>();
        this.num2name = new HashMap<String,ProPhoneNumber>();
    }
}