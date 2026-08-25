public class atm 
{
    private String accName;
    private double balance;
    private int pin;
    private long accNo;

    public String getaccName()
    {
        return accName;
    }
    
    public double getbalance()
    {
        return balance;
    }
    public void set(double b)
    {
        balance=b;
    }
    public int getpin()
    {
        return pin;
    }
    public void setpin(int p)
    {
        pin=p;
    }
    public long accNo(){
        return accNo;
    }
   
}
