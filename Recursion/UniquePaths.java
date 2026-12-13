package Recursion;

import java.util.Scanner;

public class UniquePaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number or rows : ");
        int m = sc.nextInt();
        System.out.print("Enter number or columns : ");
        int n = sc.nextInt();
        System.out.println(uniquepaths_cal(n,m));
        sc.close();
    }
    public static long uniquepaths_cal(int x, int y){
        if(y==1){
            return 1;
        }
        return uniquepaths_cal(x,y-1);
    } 
}
