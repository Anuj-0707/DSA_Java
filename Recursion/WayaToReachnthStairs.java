package Recursion;

import java.util.Scanner;

public class WayaToReachnthStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of stairs : ");
        int n = sc.nextInt();
        System.out.println(ways(n));
        sc.close();
    }
    public static int ways(int x){
        if(x==1 || x==0){
            return 1;
        }
        return ways(x-1)+ways(x-2);
    }
}
