/*public class Strprob1 
{
    public static void main(String[] args)
    {
        String s1="Banglore";
        for(int i=0;i<=s1.length()-1;i++)
        {
            System.out.println(s1.charAt(i));
        }
    }
}
 */
/* */
/*public class Strprob1
{
    public static void main(String[] args)
    {
        String s = "Bangalore";

        String result = s.toUpperCase();

        System.out.println(result);
    }
}*/
/*public class Strprob1
{
    public static void main(String[] args){
    String s = "Bangalore";
    for(int i=0;i<s.length()-1;i++)
    {
        char c= s.charAt(i);
        if(c>='a'&&c<='z')
        {
            c=(char)(c-32);
        }
        System.out.println(c);
    }
}
}*/

/*public class Strprob1
{
    public static void main(String[] args){
    String s = "Bangalore";
    String res="";
    for(int i=0;i<s.length()-1;i++)
    {
        char c= s.charAt(i);
        if(c>='A'&&c<='Z')
        {
            c=(char)(c+32);
        }
        res=res+c;
    }
    System.out.println(res);
}
}*/
/*public class Strprob1
{
    public static void main(String[] args)
    {
        String s="Banglore is Busy";
        String res="";
        for(int i=0;i<s.length();i++)
        {
            char c= s.charAt(i);
            if(c>='A'&&c<='Z')
            {
                c=(char)(c+32);
            }
            res=c+res;
        }
        System.out.println(res);
    }
}*/
/*public class Strprob1
{
    public static void main(String[] args){
     String s = "bangaluru is busy";
        String res = "";

        String[] words = s.split(" ");

        for (int i = 0; i < words.length; i++) {
            for (int j = words[i].length() - 1; j >= 0; j--) {
                res = res + words[i].charAt(j);
            }

            if (i != words.length - 1) {
                res = res + " ";
            }
        }

        System.out.println(res);
}
}*/

/*public class Strprob1
{
    public static void main(String[] args)
    {
        String s="bhfY^W#*gkk787";
        for(int i=0;i<=s.length()-1;i++)
        {
            char c=s.charAt(i);
            System.out.print(c+"------>");
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {
                System.out.println("vowel");
            }
            else if(c>='a'&&c<='z'||c>='A'&&c<='Z')
            {
                System.out.println("consonant");
            }
            else if(c>='0'&&c<='9')
            {
                System.out.println("number");
            }
            else
            {
                System.out.println("Special");
            }
        }
    }
}*/
public class Strprob1
{
    public static void main(String[] args)
    {
        String s1 = "listen";
        String s2 = "silent";

        if(s1.length() != s2.length())
        {
            System.out.println("Not Anagram");
        }
        else
        {
            int count = 0;

            for(int i=0; i<s1.length(); i++)
            {
                for(int j=0; j<s2.length(); j++)
                {
                    if(s1.charAt(i) == s2.charAt(j))
                    {
                        count++;
                        break;
                    }
                }
            }

            if(count == s1.length())
                System.out.println("Anagram");
            else
                System.out.println("Not Anagram");
        }
    }
}
