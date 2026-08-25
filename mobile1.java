public class mobile1
{
    String brand;
    String model;
    int ram;
    int storage;
    double price;
    String color;

    // Constructor 1
    mobile1(String b)
    {
        this.brand = b;
    }

    // Constructor 2
    mobile1(String b, String m)
    {
        this(b);                 // calls Constructor 1
        this.model = m;
    }

    // Constructor 3
    mobile1(String b, String m, int r)
    {
        this(b, m);              // calls Constructor 2
        this.ram = r;
    }

    // Constructor 4
    mobile1(String b, String m, int r, int s, int p, String c)
    {
        this(b, m, r);           // calls Constructor 3
        this.storage = s;
        this.price = p;
        this.color = c;
    }

    public void details()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }

    public static void main(String args[])
    {
        mobile1 mob1 =
            new mobile1("Nothing", "3a", 8, 256, 28500, "Black");

        mob1.details();
        
    }
}