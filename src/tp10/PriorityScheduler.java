package tp10;

import java.util.List;
import java.lang.StringBuilder;

public class PriorityScheduler implements IScheduler<IPriority> {
    protected List<SchedulingQueue<IPriority>> queues;

    public PriorityScheduler(int nombre_queues){
        for(int i=0; i<nombre_queues;i++){
            queues.add(new SchedulingQueue<>());
        }
    }

    public void addElement(IPriority element){
        if(element.getPriority()>queues.size()){
            this.queues.add((SchedulingQueue<IPriority>) element);
        }else{
            this.queues.add(element.getPriority(),(SchedulingQueue<IPriority>) element);
        }
    }
    public IPriority highestPriority(){
        if(!this.queues.isEmpty()){
            return (IPriority) this.queues.remove(0); //jsp
        }
        return null;
    }
    public boolean isEmpty(){
        return this.queues.isEmpty();
    }
    public int size(){
        return this.queues.size();
    }
    public int size(int priority){
        return this.queues.get(priority).size();
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("PriorityQueue:\n");
        for(int i=0; i<this.size();i+=1){
            sb.append(this.queues.get(i).toString());
        }
        return sb.toString();
    }
}
