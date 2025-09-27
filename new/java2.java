import java.util.*;

class java2
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student  id: ");
        int id = sc.nextInt();
        System.out.println("Enter student  name: ");
        String name = sc.next();
        System.out.println("Enter student  age: ");
        short age = sc.nextShort();
        System.out.println("Enter student  per: ");
        float per = sc.nextFloat();
        System.out.println("-----------------------------------");
        System.out.println("|Student details are:             |");
        System.out.println("|Student id is: " +id+ "               |");
        System.out.println("|Student name is: " +name);
        System.out.println("|Student age is: " +age);
        System.out.println("|Student per is: " +per);
        System.out.println("-----------------------------------");
        sc.close();
    }
}