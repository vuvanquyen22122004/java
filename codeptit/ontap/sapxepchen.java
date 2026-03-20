
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
public class sapxepchen {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[]= new int[101];
        for(int i=0;i<n;i++){
            a[i]= sc.nextInt();
        }
        int cnt=0;
        while(true){
            int  ok=0;
            for(int i=0;i<n-1;i++){
                if(a[i+1]<a[i]) ok=1;
            }
            if(ok==0) return ;
            cnt +=1;
            System.out.print("Buoc "+ cnt+": ");
            
        
        for(int i=0;i<n-1;i++){
            if(a[i+1]<a[i]){
                int x = a[i];
                a[i]=a[i+1];
                a[i+1]=x;
        }
    }
        for(int h=0;h<n;h++){
            System.out.print(a[h]+" ");
        }
        System.out.println();
        
}
    }
}
