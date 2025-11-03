class Test {

  static int b = 20;
  static String name = "james";

static void m1()

{
  Test x = new Test();
System.out.println(b);
System.out.println(name);
System.out.println(x.b);
System.out.println(Test.b);

   
}
  public static void main (String[] args)

{
  
    Test.m1();
  }
}


