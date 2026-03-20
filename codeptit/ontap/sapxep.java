/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 
 * @author vuvan
 */
public class sapxep {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int a[]= new int [n+1];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        
          
        for(int i=0;i<n-1;i++){
            int z=i+1;
             System.out.print("Buoc "+ z +": ");
            for(int j=i+1;j<n;j++){
                if(a[j]<a[i]){
                    int x=a[i];
                    a[i]=a[j];
                    a[j]=x;
                }
            }
            for(int h=0;h<n;h++){
            System.out.print(a[h]+" ");
        }
        System.out.println();
       
        }
       
       
            
        }
    }
    

