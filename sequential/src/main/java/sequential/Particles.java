package sequential;
import java.awt.Color;
public class Particles{
    double x;
    double y;
    double charge;
    double vx;
    double vy;
    Color color;

    public Particles(double x, double y, double charge, double vx, double vy, Color color) {
        this.x = x;
        this.y =y ;
        this.charge = charge;
        this.vx= vx;
        this.vy =vy ;
        this.color = color;
    }
}
