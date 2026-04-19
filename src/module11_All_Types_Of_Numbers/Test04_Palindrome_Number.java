package module11_All_Types_Of_Numbers;

public class Test04_Palindrome_Number {

    public static void main(String[] args) {
        // reverse a number
        int n = 123454321;
        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        if (rev == original) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
