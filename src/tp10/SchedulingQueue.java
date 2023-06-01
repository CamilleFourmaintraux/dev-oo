package tp10;

import java.util.LinkedList;

public class SchedulingQueue<T> implements IScheduler<T>{
    public static int queueCounter=0;
    private int id;
    protected LinkedList<T> theQueue;

    public SchedulingQueue(){
        this.theQueue=new LinkedList<T>();
        this.id=queueCounter;
        queueCounter+=1;
    }

    public int getId(){
        return this.id;
    }

    public String toString(){
        return "Queue"+this.id+" -> "+this.theQueue;
    }

    public void addElement(T element){
        try{
            this.theQueue.add(element);
        }
        catch(NullPointerException npe){
            System.out.println("NullPointerException");
            npe.printStackTrace();
        }
        catch(Exception e){
            System.out.println("Exception");
            e.printStackTrace();
        }
        
    };
    public T highestPriority(){
        if(!this.theQueue.isEmpty()){
            return this.theQueue.remove(0);
        }
        return null;
    }
    public boolean isEmpty(){
        return this.theQueue.isEmpty();
    }
    public int size(){
        return this.theQueue.size();
    }
}