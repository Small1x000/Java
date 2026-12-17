package models;

public class Point {
    private double x;
    private double y;
    public Point(double x, double y){
        this.x=x;
        this.y=y;

    }
   public double distance(Point dest) {
       double distancex = dest.x - this.x;
       double distancey = dest.y - this.y;
       return Math.sqrt(distancex * distancex + distancey * distancey);
   }
       public String toString() {    // toString
           return "(" + x + ", " + y + ")";
       }

}
