package tp10;

import java.util.Collections;

public class PrioritySchedulingQueue<T extends IPriority> extends SchedulingQueue<T> {
    public void addElement(T element){
        this.theQueue.add(element);
        Collections.sort(theQueue, new MyComparator());
    };
}