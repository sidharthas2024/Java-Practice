import java.util.Scanner;

public class palindrome{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int r, sum = 0, temp;
        System.out.println("enter the number to be checked: ");
        int n = sc.nextInt();
        temp = n;
        while (n > 0) {
            r = n % 10;
            sum = (sum * 10) + r;
            n = n / 10;
        }
        if (temp == sum)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");
    }
}

