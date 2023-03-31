package tpqc.tp03;

public class UseStudent{
    public static void main(String[]args){
        Student1 s1 = new Student1("Alice","a");
        Student2 s2 = new Student2("Bruno","b",20);
        Student2 s3 = new Student2("Clement","c",30);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}