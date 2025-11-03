class Test {

int  m1 (int x){
System.out.println("m1() method ");
return x;
}
int m2 (int y){
System.out.println("m2() method ");
return y;
}
public static void main (String[] args){
 
Test t = new Test();
int a = t.m1(10);
System.out.println("m1() method return value ="+a );
int b = t.m2(20);
System.out.println("m2() method return value ="+b );
System.out.println("  addtion ="+(a+b) );
}
}