class instagram2019
{
    public void post()
    {
        System.out.println("Pics and Videos");
    }
    public void dm()
    {
        System.out.println("Text");
    }
}
class instagram2020 extends instagram2019
{
    public void reels()
    {
        System.out.println("Tik tok gone");
    }
}
class PlayStore{

 public static void main(String[] args) {
        instagram2020 v1= new instagram2020();
        v1.post();
        v1.dm();
        v1.reels();
    }
}