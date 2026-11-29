package Recursion;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,3,4,6,7,9,10,12,56,78,89,96,105,112};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to search : ");
        int ele = sc.nextInt();
        System.out.println(Binary_Search(arr, ele, 0, arr.length-1));
        sc.close();
    }
    public static int Binary_Search(int[] arr,int ele,int start,int end){
        if(start>end) return -1;
        int mid = (start+end)/2;
        if(arr[mid]==ele){
            return mid;
        }
        else if(ele>mid){
            return Binary_Search(arr, ele, mid+1, end);
        }
        else{
            return Binary_Search(arr, ele, start, mid-1);
        }
    }
}
