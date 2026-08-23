class mobile
{
    String brand;
    String model;
    int ram;
    int storage;
    int price;
    String color;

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
}
class MobDetails extends mobile
{
    public static void main(String args[])
    {
        MobDetails mob1= new MobDetails();
        MobDetails mob2= new MobDetails();
        mob1.brand="Nothing";
        mob1.model="3A Lite";
        mob1.ram=8;
        mob1.storage=256;
        mob1.price=22000;
        mob1.color="Black";
        mob2.brand="Nothing";
        mob2.model="4A ";
        mob2.ram=16;
        mob2.storage=256;
        mob2.price=30000;
        mob2.color="Blue";
        mob1.details();
        mob1.range();
        mob2.details();
        mob2.range();

    }
        
}