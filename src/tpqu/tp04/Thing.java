package tpqu.tp04;

public class Thing{

    private String name;
    private int quantity;
    private Container container;

    private Thing(String name, int q, Container c){
        this.name=name;
        this.container=c;
        if(q>this.container.getCapacity()){
            this.quantity=0;
        }else{
            this.quantity=q;
        }
    }

    public boolean setQuantity(int quantity){
        try{
            if (quantity>this.container.getCapacity()){
                throw new ExtendedException();
            }else{
                this.quantity=quantity;
                return true;
            }
        }
        catch(ExtendedException ee){
            if (transferToLargerContainer()){
                this.setQuantity(this.getQuantity());
                return true;
            }else{
                this.quantity=0;
                return false;
            }
        }
    }

    public boolean transferToLargerContainer(){
        if (this.container.ordinal()<2){
            Container[] tabC = Container.values();
            this.container=tabC[this.container.ordinal()+1];
            return true;
        }
        return false;
    }

    public boolean add(int quantity){
        return this.setQuantity(this.getQuantity()+quantity);
    }

    public String getName(){
        return this.name;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public Container getContainer(){
        return this.container;
    }

    public String toString(){
        return "Thing [name="+this.name+", quantity="+this.quantity+", container="+this.container.toString()+"]";
    }

    public static void main(String[] args) {
        Thing ch1 = new Thing("uneThing", 3, Container.BOX);
        System.out.println(ch1);
        if(!ch1.add(20)){
            System.out.println("Addition impossible !");
        };
        System.out.println(ch1 + "\n");
        Thing ch2 = new Thing("maThing", 12, Container.BOX);
        System.out.println(ch2);
        if(!ch1.add(60)){
            System.out.println("Addition impossible !");
        };
        System.out.println(ch2 + "\n");
    }

}