class Test{

  static void Test ()
{
System.out.println("method m1");
}
Test ()
{
System.out.println("constructor m1");

}
public static void main (String[] args){
Test();
Test.Test();
//Test t = new Test();
//t.Test();
new Test().Test();
}
}

