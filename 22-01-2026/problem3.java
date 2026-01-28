import java.util.*;
public class problem3 {

    public void add(int a,int b){
        System.out.println(a+b);
    }

    public void isEven(int c){
        if(c%2==0){
            System.out.println("number is even");
        }
        else{
            System.out.println("number is not even");
        }
    }

    public void findFactorial(int d){
        int f=1;
        for(int i=1;i<=d;i++){
            f=f*i;
        }
        System.out.println(f);
    }
    public static void main(String[] args) {
        problem3 meth = new problem3();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number");
        int b = sc.nextInt();
        System.out.println("Enter third number");
        int c = sc.nextInt();
        System.out.println("Enter fourth number");
        int d = sc.nextInt();
        System.out.println("sum of two numbers is:");
        meth.add(a, b);
        meth.isEven(c);
        System.out.println("factorial of the number is:");
        meth.findFactorial(d);
    }
}
