public class SmallestDigit 
{
    public static void smallest(int num)
{
int min= num%10;
while(num!=0)
{
int dig=num%10;
if(dig<min)
min=dig;
num/=10;
}
System.out.println(min);
}
public static void main(String[] args) {
smallest (7684369);
}
}

