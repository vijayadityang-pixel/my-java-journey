class zomato
{
    public void order(String item)
    {
        System.out.println("Ordered: "+item);
    }

    public void order(String item, int qun)
    {
        System.out.println("Ordered: "+item+ " of "+ qun +" Plates");
    }
    public void order(String item, int qun,String sides, String location)
    {
        System.out.println("Ordered: "+item+ " of "+ qun +" Plates with"+ sides+ "from"+ location);
    }
}
class Instal
{
    public static void main(String[] args) 
    {
        zomato z = new zomato();
            z.order("Biriyani",2,"Pepsi","BiriyaniByKilo");
        
    }
}