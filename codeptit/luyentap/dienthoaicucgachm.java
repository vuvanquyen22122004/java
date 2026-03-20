/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class dienthoaicucgachm {
    public static int solve(char c){
        if(c=='A'||c=='B'||c=='C') return 2;
        else if (c=='D'||c=='E'||c=='F') return 3;
        else if (c=='G'||c=='H'||c=='I') return 4;
        else if (c=='J'||c=='K'||c=='L') return 5;
        else if (c=='M'||c=='N'||c=='O') return 6;
        else if (c=='P'||c=='Q'||c=='R'||c=='S') return 7;
        else if (c=='T'||c=='U'||c=='V') return 8;
        return 9;
       
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s = sc.nextLine().toUpperCase();
            String re = ""; // SỬA THÀNH CHUỖI RỖNG
            for(int i=0;i<s.length();i++){
                re+=(char)(solve(s.charAt(i))+'0');      
            }
            int l=0,r=re.length()-1;
            boolean ok= true;
            while(l<=r){
                if(re.charAt(l)!=re.charAt(r)){
                    ok=false;
                    break;
                }
                l++;
                r--;
            }
            if(ok == true){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
            
        }
        sc.close();
        
    }
    
}
