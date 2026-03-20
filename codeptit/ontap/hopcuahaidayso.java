/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
public class hopcuahaidayso {
    public static void main(String []args){
        
    
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int m = sc.nextInt();
    int a[]= new int[1001];
    int b[]= new int [1001];
    int ans[]= new int [1001];
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
        ans[a[i]]=1;
}
    for(int j=0;j<m;j++){
        b[j]=sc.nextInt();
        if(ans[b[j]]==0){
            ans[b[j]]=1;
    }
    }
        for(int i=0;i<1001;i++){
            if(ans[i]!=0){
                System.out.print(i+" ");
            }
    
    
}
    }
    
}
