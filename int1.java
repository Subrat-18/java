interface a {
  System.out.println( "hello" );
}
interface b extends a {
 System.out.println("hii");
}
intearface c extends a,b {
System.out.println("who");
}
class d  implements c {
System.out.println("why");
}
class e extends d {
 System.out.println(what);
}
class f extends e implements a {
System.out.println(where);

}

class Test {
 public static void main (String[] args){
   
    Test.a();
    Test.b();
   Test.c();
   }
}    
   

