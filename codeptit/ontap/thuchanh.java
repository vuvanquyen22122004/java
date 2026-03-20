/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class human{
    private int age;
    private String name;
    public human(){
        age = 12;
        name = "vu van quyen";
        
    }
    public human(int age , String name){
        this.age = age;
        this.name = name;
    };
   
    public void in(){
         System.out.println(this.age + " "+ this.name);
    }
    
}
public class thuchanh {
    public static void main(String [] args){
        human obj = new human();
        human obj1 = new human(22," vu the duyet");
        obj.in();
        obj1.in();
    }
    
}
