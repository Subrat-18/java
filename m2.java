class X{}
class Y{}
class Z{}
class Java{}
class Python{}
class C{}
class Book{}
class Pen{}
class Pencil{}


class  Employee{

void getDetails (X x, Y y,Z z)
{
System.out.println("geDetails() method");
System.out.println(x);
System.out.println(y);
System.out.println(z);
}
void setDetails (Java j,Python p ,C c)
{
System.out.println("setDetails()method");
System.out.println(j);
System.out.println(p);
System.out.println(c);
}
void acessDetails (Book book,Pen pen,Pencil pencil)
{
System.out.println("acessDetails() method");
System.out.println(book);
System.out.println(pen);
System.out.println(pencil);
}
public static void main(String[] args)
{
Employee e = new Employee();
 X x =new X();
 Y y = new Y();
 Z z = new Z();
e.getDetails(x,y,z);



Java j = new Java();
Python p = new Python();
C c = new C();
e.setDetails(j,p,c);


Book b = new Book();
Pen wr = new Pen();
Pencil dr = new Pencil();
e.acessDetails(b,wr,dr);

}
}