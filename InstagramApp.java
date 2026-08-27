class InstagramApp extends instagram
{
    void postPhoto()
    {
        System.out.println("Photo posted on Instagram");
    }

    void likePost()
    {
        System.out.println("Post liked");
    }

    void followUser()
    {
        System.out.println("User followed");
    }

    public static void main(String[] args)
    {
        instagram i = new InstagramApp();

        i.postPhoto();
        i.likePost();
        i.followUser();
    }
}