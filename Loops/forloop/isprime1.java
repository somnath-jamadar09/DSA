// with better optimized code

import java.util.*;
public class problem2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values you want to check");
        int t = sc.nextInt();

        for(int i=0; i<t; i++){
            int n = sc.nextInt();

            int count = 0;
            for(int div=2; div*div <=n; div++){
                if(n%div==0){
                    count++;
                    break;
                }
            }

            if(count==0){
                System.out.println("Prime");
            }
            else{
                System.out.println("Not prime");
            }
        }
    }
}