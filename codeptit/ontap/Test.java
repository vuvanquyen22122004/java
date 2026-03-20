/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
    
public class Test {
    public static boolean isStudentCodeValid(String code) {
        String regex = "^[Bb]{1}\\d{2}[A-Za-z]{4}\\d{3}$";
        return code != null && code.matches(regex);
    }


    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "B20DCCN001";
        System.out.println(isStudentCodeValid(str1) + " " + isStudentCodeValid(str2));
    }
}

