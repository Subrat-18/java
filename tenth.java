//write a programme to enter somr integer at runtime and to find total no you have to enter and summation all number  

class Test{

 public static void main (String[] args) 
{

int sum =0;


  for (int i=0;i<args.length;i++)
{
  // System.out.println(Integer.parseInt(args[i]));
sum = sum+Integer.parseInt(args[i]);
System.out.println(sum);

   

}
System.out.println("total nimber insersted" +args.length);
System.out.println("summation" + sum);

}
     }