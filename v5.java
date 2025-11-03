class Test {
  static int a = 10;
   int b = 20;
   static String name = "james";
    String s = "tom";
static void show()
{
Test n = new Test();
System.out.println(a);
System.out.println(n.b);
System.out.println(name);
System.out.println(n.s);
System.out.println(Test.a);
System.out.println(Test.name);
}
void display()
{
Test n = new Test();
System.out.println(a);
System.out.println(n.b);
System.out.println(name);
System.out.println(n.s);
}
public static void main (String[] args)
{
Test n = new Test();
System.out.println(a);
System.out.println(n.b);
System.out.println(name);
System.out.println(n.s);
System.out.println(a);
Test.show();
n.display();

}
}
