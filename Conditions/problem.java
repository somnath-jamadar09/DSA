//using nested loop
import java.util.*;

public class problem{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student marks");
        int marks = sc.nextInt();

        if(marks>90){
            System.out.println("Excellent");
        }
        else{
            if(marks>80 && marks<=90){
                System.out.println("Good");
            }
            else{
                if(marks>70 && marks<=80){
                    System.out.println("Fair");
                }
                else{
                    if(marks>60 && marks<=69){
                        System.out.println("meets the expectation");
                    }
                    else{
                        System.out.println("below par");
                    }
                }
            }
        }
        
    }
}