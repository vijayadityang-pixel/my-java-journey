import java.util.Scanner;

public class samedigit 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int last = n % 10;
        boolean same = true;

        while(n > 0)
        {
            int digit = n % 10;

            if(digit != last)
            {
                same = false;
                break;
            }

            n = n / 10;
        }

        if(same)
            System.out.println("All digits are same");
        else
            System.out.println("All digits are not same");
    }
}
