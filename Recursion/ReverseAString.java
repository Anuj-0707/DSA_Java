package Recursion;

import java.util.Scanner;

public class ReverseAString {
    public static void main(String[] args) {
        System.out.println("Enter a String");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int len = str.length();
        StringBuilder sb = new StringBuilder();
        System.out.println(rev_str(str,len,sb));
        sc.close();
    }
    public static String rev_str(String str,int l,StringBuilder new_str){
        if(l==0){
            return new_str.toString();
        }
        new_str.append(str.charAt(l-1));
        return rev_str(str,l-1,new_str);
    }
}