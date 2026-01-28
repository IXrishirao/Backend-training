import java.util.*;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The natural numbers are:");
        for(int i=1;i<=n;i++){
            System.out.print(i+" ");
        }

        System.out.println();
        System.out.println("The even numbers are:");
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }
        
        System.out.println();
        System.out.println("The sum of numbers are:");
        int sum = 0;
        for(int i=1;i<=n;i++){
            sum += i;
        }
        System.out.println(sum);
    }
}
