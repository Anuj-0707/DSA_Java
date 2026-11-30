package Recursion;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fact(n));
        sc.close();
    }
    public static int fact(int x){
        if(x<=1){
            return 1;
        }
        return x*fact(x-1);
    }
}
