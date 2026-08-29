public class smallDigit 
{
    public static int smallest(int num, int limit) {

        int min = 10;
        while (num != 0) {
            int dig = num % 10;
            if (dig < min && dig > limit) {
                min = dig;
            }
            num /= 10;
        }
        return min;
    }
    public static void main(String[] args) {
        int num = 7684369;
        int m1 = smallest(num, -1);
        int m2 = smallest(num, m1);
        int m3 = smallest(num, m2);
        System.out.println("smallest = " + m1);
        System.out.println("Second smallest = " + m2);
        System.out.println("Third smallest = " + m3);
    }
}

