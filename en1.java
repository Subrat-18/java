class Test {
 private int x = 10;
int m1()
{
return x;
}

}
class Demo {
public static void main (String[] args)
{
Test t = new Test();
int m = t.m1();
System.out.println("the value of x is"+m);
}
}