import java.util.*;
public class prime2{
    public static void main(String args[]){
        Scanner sc = new scanner(System.in);
        int low = sc.nextInt();
        int high = sc.nextInt();

        for(int n = low; n<=high; n++){
            int count = 0;

            for(int div = 2; div*div <=n; div++){
                if(n%div==0){
                    count++;
                    break;
                }

                if(count==0){
                    System.out.println(n);
                }
            }
        }
    }
}