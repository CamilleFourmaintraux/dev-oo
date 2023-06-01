package tp10;

import java.util.Comparator;

public class MyComparator implements Comparator<IPriority>{

    @Override
    public int compare(IPriority arg0, IPriority arg1) {
        return arg0.getPriority()-arg1.getPriority();
    }
    
}