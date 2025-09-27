import java.util.*;
class loop 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
       /* for(int count=1; count<=10; count++) {
            System.out.println("Hello World");
        }*/
        /*for(int i=0; i<=10; i++) {
            System.out.println(i+" ");*/

       // int i=0;
        /*while(i<=10) {  
            System.out.println(i+" ");
            i++;*/
        /*do {    
            System.out.println(i+" ");
            i++;
        }while(i<=12);*/

        /*nt i=12;
        while(i<11) {  
            System.out.println("hello world");
            i++;

        }
        do {    
            System.out.println("hello world");
            i++;
        }while(i<11);*/

        
        int sum=0;
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        for(int i=0;i<=num;i++) {
           sum=sum+i;}
            System.out.println("The sum is: "+sum);
        
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++) {
            System.out.println(n+" * "+i+" = "+n*i);
        }
            
    }
}


   
