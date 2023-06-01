package tp10;

public class Task implements IPriority{
    private int priority;
    private String label;

    public Task(String label, int priority){
        this.label=label;
        this.priority=priority;
    }

    public int getPriority(){
        return this.priority;
    }
    public String getLabel(){
        return this.label;
    }
    public void setLabel(String newLabel){
        this.label=newLabel;
    }
    public String toString(){
        return ""+this.getClass()+":"+this.label+"("+this.priority+")";
    }
}