/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class animal{
    private String ten;
    public animal(String name){
        System.out.print("hello "+name);
    
}
    
}
class concho extends animal{

    public concho(String name) {
        super(name);
    }
    
    
}
public class tangia {
    public static void main(String []args){
        concho c = new concho("vu van quyen");
        
    }
    
}
