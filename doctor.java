class Doctor
{
    String name;
    int experience;

    Doctor(String name, int experience)
    {
        this.name = name;
        this.experience = experience;

        System.out.println("Doctor constructor");
    }

    public void checkup()
    {
        System.out.println(name + " performs general checkup");
    }
}

class Dermatologist extends Doctor
{
    String specialization;

    Dermatologist(String name, int experience, String specialization)
    {
        super(name, experience);

        this.specialization = specialization;

        System.out.println("Dermatologist constructor");
    }

    public void skinTreatment()
    {
        System.out.println(name + " treats skin problems");
        System.out.println("Specialization: " + specialization);
    }
}

class Hospital
{
    public static void main(String[] args)
    {
        Dermatologist d1 = new Dermatologist(
            "Dr. Rahul",
            10,
            "Skin and Hair"
        );

        d1.checkup();
        d1.skinTreatment();
    }
}