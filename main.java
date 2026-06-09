public class main {
    public static int  printNum(int x,int n){
        if(n ==0){
            return 1;
        }
        if(n == 0){
            return 0;
        }

        int xpow = printNum(x, n-1);
        int pow = x * xpow;
        return pow;
    }
     
public static void main(String[] args) {
    int x=5;
    int n=2;
    int ans =printNum(x, n);
    System.out.println(ans);
}}