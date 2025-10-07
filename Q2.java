// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    //int count=0;
    public static int noc(String s,int n){
        if(n==0){
            System.out.println(s);
            return 1;
        };
       int  a=noc(s + "H", n - 1);
       int  b=noc(s + "T", n - 1);
        
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt();
        int v=noc(" ",n);
        System.out.println(v);
    }
}
