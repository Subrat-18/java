class Student{

 String sName ;
  int sRoll;
void StudentDetails(){
System.out.println( "Student name is :"+sName);

System.out.println( "Student name is :"+sRoll);
}
Student (String sName,int sRoll){

this.sName = sName;
this.sRoll = sRoll;
}
public static void main (String[] args){

Student s1 = new Student("Satya",100);
s1.StudentDetails();

Student s2 = new Student("Prabhu",101);
s2.StudentDetails();

Student s3 = new Student("Devraj",103);
s3.StudentDetails();

Student s4 = new Student("Subrat",104);
s4.StudentDetails();
}

}