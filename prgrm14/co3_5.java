import java.util.*;
interface Sports 
{
   public void sport_getData();
   public void sport_dispData();
}

class Student 
{
  String name;
  int roll_no;
  int score;
  Student(String name, int roll, int m1) 
  {
    this.name = name;
    this.roll_no = roll;
    this.score = m1;
  }
  void display() 
  {
   System.out.println("\n--- Student Details ---");
   System.out.println("Name of Student: " + name);
   System.out.println("Roll Number: " + roll_no);
   System.out.println("Academic Score: " + score);
   }
}
class Result extends Student implements Sports 
{
 int sports_score;
 Scanner sc = new Scanner(System.in);
 Result(String name, int roll, int m1) 
 {
  super(name, roll, m1);
 }
 public void sport_getData()
 {
  System.out.println("Enter the score you obtained in sports:");
  sports_score = sc.nextInt();
 }
 public void sport_dispData() 
 {
  System.out.println("Sports score: " + sports_score);
  }
}
class co3_5 
{
 public static void main(String args[]) 
 {
  String name;
  int roll, mark;
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter the name: ");
  name = sc.nextLine();
  System.out.print("Enter the Roll no: ");
  roll = sc.nextInt();
  System.out.print("Enter the academic score: ");
  mark = sc.nextInt();
  Result re = new Result(name, roll, mark);     
  re.sport_getData();  
  re.display();
  re.sport_dispData();
 }
}
