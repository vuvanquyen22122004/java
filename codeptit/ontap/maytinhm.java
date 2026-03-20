/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class Calc{
    public int solve(int a,int b){
        return a+b;
    }
    public int solve1(int a,int b){
        return a-b;
}
}
class calcpro extends Calc{
    public int mul(int a,int b){
        return a*b;
    }
     public int div(int a,int b){
        return a/b;
    }
}
public class maytinhm {
    public static void main(String []args){
        calcpro x = new calcpro();
        int a= x.solve(3,5);
        int b= x.solve1(3,5);
        int c= x.mul(3,5);
        int d= x.div(3,5);
        System.out.println(a+" "+b+" "+c+" "+d+" ");
        
        
    }
        
    }
    

