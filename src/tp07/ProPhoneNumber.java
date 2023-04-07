package tp07;
import tdOO.td01.PhoneNumber;

public class ProPhoneNumber{
    private UniversityDepartment dept;
    private String numbers;

    public ProPhoneNumber(String nums, UniversityDepartment dept){
        this.dept=dept;
        this.numbers=nums;
    }
    public UniversityDepartment getDepartment(){
        return this.dept;
    }

    public String internToString(){
        return ""+this.dept.getDiallingCode()+this.numbers+"(";//+this.getLabelShort()+")";
    }
    public String externToString(){
        return "+33.3.20.0"+this.dept.getDiallingCode()+"."+this.numbers.substring(0,2)+"."+this.numbers.substring(2,4);//NUL a revoir
    }
    public boolean equals(Object obj){
        if(this==obj) return true;
        if(obj==null) return false;
        if(this.getClass()!=obj.getClass()) return false;
        ProPhoneNumber other = (ProPhoneNumber) obj;
        if (this.dept==null){
            if(other.dept!=null) return false;
        } else if (!this.dept.equals(other.dept)) return false;
        if (this.numbers==null){
            if(other.numbers!=null) return false;
        } else if (!this.numbers.equals(other.numbers)) return false;
        return true;
    }
    public boolean equals(String fourDigits){
        return this.numbers.equals(fourDigits);
    }
}