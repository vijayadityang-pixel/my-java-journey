import java.util.Scanner;
class scanner
{
    public static void main(String args[])
    {
    
    Scanner sc =new Scanner(System.in);
    int num= sc.nextInt();
    int dig;
    int sum=0;

    while(num!=0)
    {
        dig=num%10;
        int n1=dig*dig*dig;
        num/=10;
        sum+=n1;
        
    }
    

    System.out.println(sum);
    sc.close();
}
}