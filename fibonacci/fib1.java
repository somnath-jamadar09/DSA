import java.util.*;
public class fib1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a=0;
        int b=1;

        for(int i=0; i<n; i++){
            System.out.println(a);
            System.out.println(b);
            int c = a+b;
            a=b;
            b=c;
        }
    }
}