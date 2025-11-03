class Test {

    static int a = 10;
    static String name = "heloo";


       void m1 () {
      
      Test t = new Test ();

        System.out.println(a+"..."+Test.a+"..."+t.a);
        System.out.println(name+"..."+Test.name+"..."+t.name);
       
 
}
     public static void main (String[]  args){
      Test t = new Test();
    System.out.println(a);
    System.out.println(name);
  t.m1();
    

}
}


