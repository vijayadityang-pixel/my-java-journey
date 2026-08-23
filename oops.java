class oops
{
    String name;
    int usn;
    long phoneNo;
    char sec;
    double cgpa;
    

    public void details()
    {
        
        System.out.println("Name:"+ name+"\nUSN:"+usn+"\nPhone No:"+phoneNo+"\nSection:"+sec+"\nCGPA:"+cgpa);
    }
     public String getName()
    {
        return name;
    }
    public void setName(String n)
    {
        name=n;
    }
    public int getUSN()
    {
        return usn;
    }
    public void setUSN(int u)
    {
        usn=u;
    }
    public long getPhoneNo()
    {
        return phoneNo;
    }
    public void setPhoneNo(long ph)
    {
        phoneNo=ph;
    }
}
class AddStudents extends oops
{
    public static void main(String args[])
    {
        AddStudents o=new AddStudents();
        o.name="Vijay";
        o.usn=123;
        o.phoneNo=12345;
        o.sec='C';
        o.cgpa=9.0;
        o.details();
        o.setName("VIJAY");
        System.out.println(o.getName());
        o.setUSN(123);
        System.out.println(o.getUSN());
        o.setPhoneNo(12345);
        System.out.println(o.getPhoneNo());


        
    }
}
