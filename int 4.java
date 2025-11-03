interface a {
void m1();
}
interface b {
void m2();
}
interface c extendes b,a {
 void m3 ();
}
class Test implements c {

public void m3 () {
 System.out.println("m3 ");
}
public void m2 () {
System.out.println("m2");
}
public void m1 () {
System.out.println("m1");
}
 public satic void main (String[] rags) {
  
a obj1 = new Test ();
b obj2 = new Test ();
c obj3 = new Test ();

obj1.m1();
obj2.m2():
obj3.m3();
}
}