import java.util.*;
class Employee
{
int id,sal;
String name,address;
Employee(int id,String name,int sal,String address)
{   
this.id=id;
this.name=name;
this.sal=sal;
this.address=address;
}
void display()
{
System.out.println("Id:"+id);
System.out.println("Name:"+name);
System.out.println("Salary:"+sal);
System.out.println("Address:"+address);
}}
class teacher extends Employee
{
String dept,sub;
teacher(int id,String name,int sal,String address,String dept,String sub)
{
super(id,name,sal,address);
this.dept=dept;
this.sub=sub;
}
void display()
{
super.display();
System.out.println("Department:"+dept);
System.out.println("Subject:"+sub);
System.out.println();
}}
public class main{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter number of teacher:");
int n=sc.nextInt();
sc.nextLine();
for(int i=0;i<n;i++)
{
 System.out.println("Enter details");
 System.out.print("Id:");
 int id=sc.nextInt();
 sc.nextLine();
 System.out.print("Name:");
 String name=sc.nextLine();
 System.out.print("Salary:");
 int sal=sc.nextInt();
 sc.nextLine();
  System.out.print("Address:");
  String address=sc.nextLine();
   System.out.print("Department:");
   String dept=sc.nextLine();
   System.out.print("Subject:");
   String sub=sc.nextLine();
   teacher t=new teacher(id,name,sal,address,dept,sub);
   t.display();
   }}}
   
   
