/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class point{
    double x, y,z,t;
    public void getter(double x, double y,double z,double t){
        this.x=x;
        this.y=y;
        this.z=z;
        this.t=t;
    }
    public double distance(double x, double y,double z,double t){
        return Math.sqrt(Math.pow(x-z,2)+ Math.pow(t-y,2));
    }
    
    
}
public class khaibaoloppoint {
    
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            point x = new point();
            double y =x.distance(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            System.out.printf("%.4f %n",y);
        }
        sc.close();
    }
    
}
