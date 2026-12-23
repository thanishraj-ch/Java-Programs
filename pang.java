import java.util.Scanner;
class pang
{
    public static void main(String[] args)
    {
              Scanner sc = new Scanner(System.in);
              String pa= sc.nextLIne();
              pa=toLower(pa);
              for(char x: pa)
              {
                if(x>='a'&&x<='z')
                {
                    System.out.println("Yes, it is a pangram");
                }
              }
    }
}
