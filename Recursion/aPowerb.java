package Recursion2;

import java.util.Scanner;

public class aPowerb {
    public static void main(String[] args) {
        //Logarithmic time complexity
        Scanner sc = new Scanner(System.in);
        long a = sc.nextInt();
        long b = sc.nextInt();
        sc.close();
        System.out.println(powmod(a, b));
        System.out.println(pow(a, b));
        System.out.println(pow(5, 10));
        
    }
    public static long pow(long a, long b){
        if(b==0){
            return 1;
        }
        long ans = pow(a,(b>>1));
        if((b&1)==0){
            return ans*ans;
        }
        else{
            return ans*ans*a;
        }
    }
    public static long powmod(long a, long b){
        long MOD = 1000000007L;
        if(b==0){
            return 1;
        }
        long ans = powmod(a,(b>>1));
        if((b&1)==0){
            return (ans*ans)%MOD;
        }
        else{
            return (((ans*ans)%MOD)*(a%MOD))%MOD;
        }
    }
    public static int pow(int a, int b){
        int ans = 1;
        while(b>0){
            if((b&1)==1){
                ans = ans*a;
            }
            a = a*a;
            b>>=1;
        }
        return ans;
    }
}
