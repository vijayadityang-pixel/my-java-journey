/*import java.util.Scanner;

public class ConditionalStmts {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int LPA = sc.nextInt();

        if (LPA >= 12) {
            System.out.println("You have succeeded in getting the high pay job");
        }
        else if (LPA >= 8) {
            System.out.println("You have succeeded in getting the medium pay job");
        }
        else {
            System.out.println("You have succeeded in getting the low pay job");
        }

        sc.close();
    }
}*/
/*import java.util.Scanner;

public class LargestOfThree{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("Largest = " + a);
        }
        else if (b > c) {
            System.out.println("Largest = " + b);
        }
        else {
            System.out.println("Largest = " + c);
        }

        sc.close();
    }
}
/*we can use ternery in this way for this
 System.out.println("Largest = " + (a > b && a > c ? a : b > c ? b : c)); */

class ConditionalStmts {
    public static void main(String[] args) {
        int day =4;
        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }
    }
}