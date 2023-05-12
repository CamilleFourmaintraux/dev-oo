package tpqu.tp04;

public class ex4{
    public static int example4() {
        int data=0;
        try {
            data = getData();
        } catch (NullPointerException e) {
            System.out.println("Erreur null");
            e.printStackTrace();
            }
        return data;
    }
    public static int getData() throws NullPointerException {
        throw new NullPointerException();
    }
    public static void main(String[] args){
        System.out.println("return de ex4:"+ex4.example4()+".");
    }
}
