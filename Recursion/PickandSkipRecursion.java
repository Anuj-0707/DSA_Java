package Recursion;

public class PickandSkipRecursion {
    public static void main(String[] args) {
        String s = "anuj";
        subsets("",s,0);
    }
    public static void subsets(String ans,String s,int x) {
        if(x==s.length()){
            System.out.print(ans+" ");
            return;
        }
        char ch = s.charAt(x);
        subsets(ans+ch, s, x+1);//pick
        subsets(ans, s, x+1);//skip
    }
}
