interface ang {
 void  m1();
void m2 ();
} 
abstract class bbsr {
void m3 ()
{
System.out.println("m3 bhubaneswar");
}
abstract void m4 ();

}
class dkl extends bbsr implements ang {
void m5 ()
{
  System.out.println("m5 dhenhanal");

}
void m4 () {
System.out.println("m4 bhubaneswar");
}
public void m2 () {
System.out.println("m2 angul");
}
public void m1 () {
System.out.println("m1 angul");
}
}
class Test {
  public static void main (String[] args){
  
ang area1 = new dkl ();
area1.m1();
area1.m2();

System.out.println("*******");
 
bbsr area2 = new dkl ();
area2.m3();
area2.m4();

System.out.println("*********");

dkl area3 = new dkl();
area3.m5();
}
}
