package tpqu.tp05;

import java.lang.StringBuilder;

public class Tabular {
    private Number[] tab;
    public Tabular(int n){
        this.tab=new Number[n];
    }
    public void set(int index, Number numb){
        this.tab[index]=numb;
    }
    public Number max(){
        Number max = this.tab[0];
        for(int i=0;i<this.tab.length;i++){
            if(max.doubleValue()<tab[i].doubleValue()){
                max=this.tab[i];
            }
        }
        return max;
    }
    public String toString(){
        StringBuilder sb = new StringBuilder("Tabular:");
        for(int i=0;i<this.tab.length;i++){
            sb.append(""+tab[i]+";");
        }
        return sb.toString();
    }

    public static void main(String[] args){
        NumberFactory factory = new NumberFactory();
        Number ns = factory.number("3");
        System.out.println("TestFactory:"+ns);
        Tabular tab = new Tabular(5);
        tab.set(0,ns);
        System.out.println(tab);
    }
}
