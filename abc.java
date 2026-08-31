import java.util.Arrays;
import java.util.Scanner;

public class abc
{
    static void findKthSmallest(int n, int k)
    {
        int[] digits = new int[10];
        int i = 0;

        while(n > 0)
        {
            digits[i] = n % 10;
            n = n / 10;
            i++;
        }

        Arrays.sort(digits, 0, i);

        System.out.println(k + "th smallest digit = " + digits[k - 1]);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        findKthSmallest(n, k);
    }
}