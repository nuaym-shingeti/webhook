
public class appTest{
  public static void main(String[] args)
  {
    int a=10;
    int b=20;
    int c=a+b;

    System.out.println("Testing java application");
    System.out.println("a:"+a);
    System.out.println("b:"+b);
    System.out.println("c:"+c);
    System.out.println("Sum:"+sum);

    if(sum==30)
      System.out.println("Test Passes");
    else
      throw new RuntimeException("Test Failed");
  }
}
