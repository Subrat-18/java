
class Calculation
{
 public static void main(String[] args){
     double num1 = Double.parseDouble(args[0]);
     double num2 = Double.parseDouble(args[1]);

      double add = num1 + num2;
       double sub = num1 - num2;
        double mul = num1 * num2;


  System.out.println("addition = "+add);
    System.out.println("subtraction = "+sub);
      System.out.println("multiplication = "+mul);
}
}