class Test {

void m1 (byte b,short s,int i)
{

System.out.println("hello m1");
System.out.println("the value of b is"+b);
System.out.println("the value of s is"+s);
System.out.println("the value of i is"+i);


}

void m2 (boolean b,double d,char c)
{

System.out.println("hii m2");
System.out.println("the value of b is "+b);
System.out.println("the value of d is"+d);
System.out.println("the value of c is "+c);
}
void m3 (long l,float f,char k)
{
System.out.println("hey m3");
System.out.println("the value of l is "+l);
System.out.println("the value of f is"+f);
System.out.println("the value of k is"+k);

}

public static void main (String[] args)
{

Test obj = new Test();
obj.m1( (byte) (10), (short)(25), (int)(58));

obj.m2(true,5.20,'a');



obj.m3(51435l,9.0f,'x');
}
}