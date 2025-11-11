import java.util.*;
public class HalfSumArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int sum1=0,sum2=0;
        for(int i=0;i<n/2;i++) sum1+=arr[i];
        for(int i=n/2;i<n;i++) sum2+=arr[i];
        System.out.println("First Half:"+sum1+" Second Half:"+sum2);
    }
}
