import java.util.*;
public class DivBy3and5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int n = sc.nextInt();
        if(n%3==0 && n%5 ==0){
            System.out.printf("%d is divisible by 3 and 5.",n);
        }else{
            System.out.printf("%d is not divisible by 3 and 5.",n);
        }
    }
}