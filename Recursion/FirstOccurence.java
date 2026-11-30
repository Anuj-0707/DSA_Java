package Recursion;

import java.util.Scanner;

public class FirstOccurence {
    public static void main(String[] args) {
        int[] arr = {1,3,4,6,6,7,9,12,12,56,78,89,89,89,89,96,105,112};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to search : ");
        int ele = sc.nextInt();
        System.out.println(Binary_Search(arr, ele, 0, arr.length-1,-1));
        sc.close();      
    }
    public static int Binary_Search(int[] arr,int ele,int start,int end,int val){
        if(start>end) return val;
        int mid = (start+end)/2;
        if(arr[mid]==ele){
            val= mid;
            return Binary_Search(arr, ele, start, mid-1,val);
        }
        else if(ele>arr[mid]){
            return Binary_Search(arr, ele, mid+1, end, val);
        }
        else{
           return Binary_Search(arr, ele, start, mid-1,val);
        }
    }
}