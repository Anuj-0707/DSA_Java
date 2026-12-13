package Recursion;

import java.util.Scanner;

public class ReverseOfaNumber {
    public static void main(String[] args) {
        int num = 0;
        System.out.print("Enter a number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(rev(n,num));
        sc.close();
    }
    public static int rev(int x, int num){
        if(x==0){
            return num;
        }
        num = (num*10)+(x%10);
        return rev(x/10,num);
    }
}
