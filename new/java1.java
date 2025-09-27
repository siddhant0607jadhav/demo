import java.util.*;

class java1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a =sc.nextInt();
        int b =sc.nextInt(); 
        int sum = a + b;
        System.out.println("The sum of two numbers is: " +a+ " and " +b+ " is: " +sum);
        sc.close();
    }
}