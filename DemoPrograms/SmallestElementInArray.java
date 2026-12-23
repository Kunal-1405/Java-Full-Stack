import java.util.*;
public class SmallestElementInArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Size of Array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter Array Elements:");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(max<arr[i]){
                max=arr[i];
            }
            
            if(min>arr[i]){
                min=arr[i];
            }
        }

        System.out.println("Max Element: "+max);
        System.out.println("Min Element: "+min);
    }
}