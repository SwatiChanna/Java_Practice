import java.util.Scanner;

public class Array12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements in an array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter new size of an array:");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.println("Enter elements to merge in an array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        int n2=n+n1;
        int[] arr2 = new int[n2];
        int count=0;
        for(int i=0;i<n;i++)
        {
            arr2[i]=arr[i];
            count++;
        }
        int j=0;
        for(int i=count;i<n2;i++)
        {
            arr2[i]=arr1[j];
            j++;
        }
        System.out.println("The array 1 elements:");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nThe array 2 elements:");
        for(int i=0;i<n1;i++)
        {
            System.out.print(arr1[i]+" ");
        }
        System.out.println("\nThe Merged array elements are:");
        for(int i=0;i<n2;i++)
        {
            System.out.print(arr2[i]+" ");
        }
    }
}
