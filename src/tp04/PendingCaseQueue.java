package tp04;
import tpOO.tp04.PendingCase;


public class PendingCaseQueue{
    private PendingCase[] myQueue;
    private int capacityMax;
    private int head;
    private int tail;

    public PendingCaseQueue(int capacity){
        this.myQueue = new PendingCase[capacity];
        this.capacityMax = capacity;
        this.head = 0;
        this.tail = 0;
    }

    public void clear(){
        for (int i = 0; i<myQueue.length; i+=1){
            this.myQueue[i]=null;
        }
        this.head=0;
        this.tail=0;
    }

    public PendingCase getPendingCase(int pos){
        return this.myQueue[pos];
    }

    private int inc(int n){
        ++n;
        if (n==myQueue.length){
            n=0;
        }
        return n;
    }

    private boolean isFullOrEmpty(){
        return this.head==this.tail;
    }

    public boolean isEmpty(){
        return this.isFullOrEmpty() && this.myQueue[head]==null;
    }

    public boolean isFull(){
        return this.isFullOrEmpty() && this.myQueue[head]!=null;
    }

    public boolean addOne(PendingCase anotherPendingCase){
        if (this.isFull()){
            return false;
        } else {
            this.myQueue[tail]=anotherPendingCase;
            tail=inc(tail);
            return true;
        }
    }

    public int size(){
        int cpt = 0;
        for (int i = 0; i<myQueue.length; i+=1){
            if (myQueue[i]!=null){
                cpt+=1;
            }
        }
        return cpt;
    }

    public PendingCase removeOne(){
        return myQueue[0];
    }

    @Override
    public String toString(){
        String chaine = "";
        for (int i = 0; i<myQueue.length; i+=1){
            if (myQueue[i]==null){
                chaine += "null ; ";
            }else{
                chaine += myQueue[i].toString()+" ; ";
            }
        }
        return chaine;
    }

    public double getTotalAmount(){
        double compteur=0;
        for (int i = 0; i<myQueue.length; i+=1){
            if (myQueue[i]!=null){
                compteur += myQueue[i].getAmount();
            }
        }
        return compteur;
    }

    public void cheating(PendingCase anotherPendingCase, int position){
        if(this.isFull()==false && this.myQueue[position] == null){
            this.myQueue[position]=anotherPendingCase;
        }
    }

    public static void main(String[] args){
        PendingCase dos1 = new PendingCase("Elon","Tesla",199.99);
        PendingCaseQueue dossiers = new PendingCaseQueue(5);
        System.out.println(dossiers.isEmpty());
        System.out.println(dossiers.isFull());
        dossiers.addOne(dos1);
        
        System.out.println(dossiers.removeOne().toString());
        System.out.println(dossiers.toString());
    }
}

// Impossible de compiler
// probleme git???