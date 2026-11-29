package Recursion;

import java.util.Scanner;

public class Decrease_Increase {
    //5static int n;
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        print(n);
    }
    // public static void inc(int x){
    //     if(x>n){
    //         return;
    //     }
    //     System.out.println(x);
    //     inc(x+1);
    // }
    // public static void dec(int x){
    //     System.out.println(x);
    //     if(x==1){
    //         inc(x);
    //         return;
    //     }
    //     dec(x-1);
    // }
    // public static void print(int x){
    //     dec(x);
    // }
    public static void print(int x){
        if(x==0){
            return;
        }
        System.out.println(x);
        print(x-1);
        if(x!=1)System.out.println(x);
    }
}
