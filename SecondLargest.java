public class SecondLargest {

    public static int largest(int num, int limit) {

        int max = -1;

        while (num != 0) {

            int dig = num % 10;

            if (dig > max && dig < limit) {
                max = dig;
            }

            num /= 10;
        }

        return max;
    }

    public static void main(String[] args) {

        int num = 7684369;

        int m1 = largest(num, 10);
        int m2 = largest(num, m1);
        int m3 = largest(num, m2);

        System.out.println("Largest = " + m1);
        System.out.println("Second Largest = " + m2);
        System.out.println("Third Largest = " + m3);
    }
}