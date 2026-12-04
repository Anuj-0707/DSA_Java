package Recursion;

import java.util.Scanner;

public class hcf {
    public static void main(String[] args) {
        // int a=6,b=7,result = 1;
        // int x = Math.min(a, b);
        // for(int i=2;i<=x;i++){
        //     if(a%i==0 && b%i==0){
        //         result = i;
        //     }
        // }
        // System.out.println(result);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int a = sc.nextInt();
        System.out.print("Enter a number : ");
        int b = sc.nextInt();
        System.out.println(hcf_cal(Math.min(a, b),Math.max(a, b)));
        System.out.println(lcm_cal(a, b));
        sc.close();

    }
    public static int hcf_cal(int x, int y){
        if(x==0){
            return y;
        }
        return hcf_cal(y%x, x);
    }
    public static int lcm_cal(int x, int y){
        return (x*y)/(hcf_cal(x, y));
    }
}
