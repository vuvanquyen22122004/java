/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Wolf extends Animal {
    
    void makeSound() {
        System.out.println("Howl!");
    }
}

public class test1 {
    public static void main(String []args){
        Animal s = new Wolf();
        s.makeSound();
    }
    
}
