class mobile
{
    String brand;
    String model;
    int ram;
    int storage;
    double price;
    String color;

    mobile(String b,String m, int r, int s, int p, String c)
    {
        this.brand=b;
        this.model=m;
        this. ram=r;
        this. storage=s;
        this. price=p;
        this. color=c;
    }
    public void details()
    {
        System.out.println("Brand: "+ brand +"\nModel "+ model +"\nStorage "+ storage +"\nPrice "+ price +"\nColor"+ color );
    }
    public void range()
    {
        if(price>=25000)
        {
            System.out.println("It is a mid budget range phone");
        }
        else{
            System.out.println("It is a higher low budget range phone");
        }
    }
   



    public static void main(String args[])
    {
        mobile mob1= new mobile("Nothing","3a",8,256,28500,"Black");
        mobile mob2= new mobile("Nothing","4a",8,256,38500,"Blue");
        
        mob1.details();
        mob1.range();
        mob2.details();
        mob2.range();

    }
        
}
