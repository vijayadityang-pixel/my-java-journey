class FindLargest {

public static void largest(int num)

{

int max= num%10;

while(num!=0)

{

int dig=num%10;

if(dig>max)

max=dig;

num/=10;

}

System.out.println(max);
}

public static void main(String[] args) {

largest (7684369);
}
}