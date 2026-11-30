package Recursion;

import java.util.Scanner;

public class EleExistInArray {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,0,5,7,6,3};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element to search : ");
        int ele = sc.nextInt();
        System.out.println(is_exist(arr,ele,0));
        sc.close();
    }
    public static boolean is_exist(int[] arr, int ele,int idx){
        if(idx==arr.length){
            return false;
        }
        if(arr[idx]==ele){
            return true;
        }
        return is_exist(arr, ele, idx+1);
    }
}
