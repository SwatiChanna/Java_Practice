import java.util.Scanner;

public class Array13 {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter size of an array:");
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter elements in an array:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
//            if (n % 2 == 0) {
//                for (int i = 0; i < n; i++) {
//                    for (int j = n; j > 0; j--) {
//                        if (arr[i] == arr[j]) {
//                            break;
//                        }
//                    }
//                }
//                System.out.println("The Array is Palindrome");
//            } else {
//                for (int i = 0; i < n / 2; i++) {
//                    for (int j = n; j > n / 2; j--) {
//                        if (arr[i] == arr[j]) {
//                            break;
//                        }
//                    }
//                }
//                System.out.println("The array is Palindrome");
//            }
//        }

                boolean isPalindrome = true;

                for (int i = 0; i < n / 2; i++) {

                    if (arr[i] != arr[n - 1 - i]) {
                        isPalindrome = false;
                        break;
                    }
                }

                if (isPalindrome) {
                    System.out.println("The array is Palindrome");
                } else {
                    System.out.println("The array is not Palindrome");
                }
            }
}


