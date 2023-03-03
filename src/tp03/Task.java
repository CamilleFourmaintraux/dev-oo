public class Task {
    private String idTask;
    private LocalDate creationDate;
    private LocalDate deadline;
    private TaskStatus state;
    private String description;
    private int duration;

    public String getId(){
        return this.idTask;
    }

    public LocalDate getCreationDate(){
        return this.creationDate;
    }

    public LocalDate getDealLine(){
        return this.deadline;
    }

    public TaskStatus getState(){
        return this.state;
    }

    public String getDescription(){
        return this.description;
    }

    public int getDuration(){
        return this.duration;
    }

    Task(String description, int duration){
        this.idTask = 1;
        this.creationDate = now();
        this.deadline = now()+duration;
        this.TaskStatus = TODO;
        this.description = description;
        this.duration = duration;
    }

    Task(String description, Localdate creation, LocalDate deadLine, int duration){
        this.idTask = 1;
        this.creationDate = creation;
        this.deadline = deadLine;
        this.TaskStatus = TODO;
        this.description = description;
        this.duration = duration;
    }

}