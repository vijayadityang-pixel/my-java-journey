class Payment
{
    double bill=10;
    public void pay()
    {
        System.out.println("Payment due: "+bill);
    }
}
class Cash extends Payment
{
    double a=20;
    public void pay()
        {
            System.out.println("Payments done with cash of"+ bill);
        }
    
}
class Casher
{
    public ststic void main(String[] args)
    {
        
    }
}