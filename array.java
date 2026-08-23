/*class array
{
    public static void main(String args[])
    {
        int [] arr={27,48,67,17,94,36,22,52};
        int max=arr[0];
        for(int i=1;i<arr.length;i++)
            {
                if(arr[i]>max)
                {
                    max=arr[i];
                }
            }
        System.out.println("The largest element in the array is: "+max);
    }
}*/
/*class array
{
    public static void main(String args[])
    {
        int [] arr={27,48,67,17,94,36,22,52};
        int max=arr[0];
        for(int i=1;i<arr.length;i++)
            {
                if(arr[i]<max)
                {
                    max=arr[i];
                }
            }
        System.out.println("The smallest element in the array is: "+max);
    }
}*/

/*class array
{
    public static void main(String args[])
    {
        int[] arr = {27, 48, 67, 17, 94, 36, 22, 52};

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 1; j <= arr[i]; j++) {
                if (arr[i] % j == 0)
                {
                    count++;
                }
            }
        

        if (count == 2) 
        {
        System.out.println(arr[i]);
        }
    }
}
}
*/
/*class array
{
    public static void main(String args[])
    {
        int[] arr = {27, 48, 67, 17, 94, 36, 22, 52};
        int j=arr.length-1;
        for (int i = 0; i < arr.length/2; i++) 
        {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j--]=temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}*/
/*class array
{
    public static void main(String args[])
    {
        int[] arr = {27, 48, 67, 17, 94, 36, 22, 52};
        
        for (int i = arr.length-1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}*/
/*class array
{
    public static void main(String args[])
    {
        int [][] arr={{1,2,3},{4,5,6},{7,8,9}};
        for(int i = 0; i < arr.length; i++)
            {
                for(int j = 0; j < arr[i].length; j++) 
                {
                System.out.print(arr[i][j]+" ");
                }
            System.out.println();
            }
    }
}*/
/*import java.util.Scanner;;
class array
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int [][] arr= new int[3][3];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i = 0; i < arr.length; i++)
            {
                for(int j = 0; j < arr[i].length; j++) 
                {
                System.out.print(arr[i][j]+" ");
                }
            System.out.println();
            }
            sc.close();
    }
}*/

/*class array
{
    public static void main(String args[])
    {
        
        int [][] arr={{17,29,31},{48,75,63},{78,89,39}};
        int max=arr[0][0];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                if(arr[i][j]>max)
                {
                    max=arr[i][j];
                }
            }
        }
        System.out.println("The largest element in the array is: "+max);            
    }
}*/

class array
{
    public static void main(String args[])
    {
        int[][] arr = {
            {17, 29, 31},
            {48, 75, 63},
            {78, 89, 39}
        };

        System.out.println("The original array is:");

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Transpose the matrix
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = i + 1; j < arr.length; j++)
            {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        System.out.println("The transposed array is:");

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}