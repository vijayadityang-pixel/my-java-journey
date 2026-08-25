class ticket 
{
    // Method 1
    public void book(String movie)
    {
        System.out.println("Booked ticket for: " + movie);
    } // Closes Method 1

    // Method 2
    public void book(String movie, int quantity)
    {
        System.out.println("Booked ticket for: " + movie + " | Number of tickets: " + quantity);
    } // Closes Method 2

    // Method 3
    public void book(String movie, int quantity, String seat)
    {
        System.out.println("Booked ticket for: " + movie + " | Number of tickets: " + quantity + " | Seat type: " + seat);
    } // Closes Method 3

} // Closes class 'ticket'

class Book
{
    public static void main(String[] args) 
    {
        ticket t = new ticket();
        t.book("Toxic", 2, "Recliner");
    }
}