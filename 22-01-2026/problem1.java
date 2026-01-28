import java.util.*;
public class problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n>0 && n%2!=0){
            System.out.println("Number is positive and odd ");
        }
        else if(n>0 && n%2==0){
            System.out.println("Number is positive and even");
        }
        else if(n<0 && n%2!=0){
            System.out.println("Number is negative and odd ");
        }
        else if(n<0 && n%2==0){
            System.out.println("Number is negative and even ");
        }
        else{
            System.out.println("Number is zero");
        }
    }
}
