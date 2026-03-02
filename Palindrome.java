import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome (int n) {
        int r = 0;
        int temp = n;

        while(n > 0) {
            r = r*10;
            r = r+(n % 10);
            n = n/10;
        }

        if(temp == r) {
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        if(isPalindrome(n)) {
            System.out.println("The Number is Palindrome.");
        }
        else {
            System.out.println("The Number is not Palindrome.");
        }
    }
}