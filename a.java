abstract class Test {

 


 abstract void m1();
void m2() {
  System.out.println("m2() method ");


} 


 public static void main (String[] args)
{

 Test t = new Test()
{
void m1 ()
 {
System.out.println("m1() method ");
}

};
 Test t1 = new Test(){
void m1 () {
System.out.println("m1() method ");
}

   };
t.m1();
t.m2();
t1.m1();
t1.m2();

}
}