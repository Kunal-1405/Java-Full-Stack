import java.util.*;
public class LargestOf3Nums{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number-1: ");
        int a = sc.nextInt();
        System.out.println("Enter the Number-2: ");
        int b = sc.nextInt();
        System.out.println("Enter the Number-3: ");
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.printf("%d is greatest.",a);
        }
        else if(b>a && b>c){
            System.out.printf("%d is greatest.",b);
        }
        else{
            System.out.printf("%d is greatest.",c);
        }
    }
}