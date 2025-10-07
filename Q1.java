//Q1 COIN TOSS
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void noc(String s,int n){
        if(n==0){
            System.out.println(s);
            return;
        }
        noc(s + "H", n - 1);
        noc(s + "T", n - 1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        noc(" ",n);
    }
}
