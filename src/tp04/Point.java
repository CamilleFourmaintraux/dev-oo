package tp04;

public class Point{
    private double x;
    private double y;

    public Point(double x, double y){
        this.x=x;
        this.y=y;
    }

    public void add(double newX, double newY){
        this.x=newX;
        this.y=newY;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public String toString(){
        return "[x="+this.x+";y="+this.y+"]";
    }
}
