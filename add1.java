import java.util.Scanner;
public class add1{
    public static void main(String[] args) {
        System.out.println("enter the two numbers");
         Scanner S = new Scanner(System.in);
        System.out.println("enter the first number");
        int n = S.nextInt();
        System.out.println(n);
        System.out.println("enter the second number");
        int m = S.nextInt();
        System.out.println(m);
        int a;
        a=n+m;
        System.out.println(a);

    }
}
