/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class giaocua2dayso {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String []s= sc.nextLine().trim().split("\\s+");
       String []c= sc.nextLine().trim().split("\\s+");
       String []d= sc.nextLine().trim().split("\\s+");
       int n = Integer.parseInt(s[0]);
       int m = Integer.parseInt((s[1]));
       int []a= new int [n];
       int [] b= new int[m];
       Set<Integer>s1=new TreeSet<>();
       
       for(int i=0;i<n;i++){
           a[i]=Integer.parseInt(c[i]);
           s1.add(a[i]);
       }
       for(int j=0;j<m;j++){
           b[j]=Integer.parseInt(d[j]);
           s1.add(b[j]);
       }
       for(Integer x:s1){
           System.out.print(x+" ");
       }
      
    }
    
}
