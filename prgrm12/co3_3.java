class person
{
String name;
String gender;
String address;
int age;
person(String name,String gender,String address,int age)
{
this.name=name;
this.gender=gender;
this.address=address;
this.age=age;
}
}
class employee extends person
{
int empid;
String companyName;
String qualification;
double salary;
employee(String name,String gender,String address,int age,int empid,String companyName,String qualification,int salary)
{
super(name,gender,address,age);
this.empid=empid;
this.companyName=companyName;
this.qualification=qualification;
this.salary=salary;
}
}
class Teacher extends employee
{
String subject;
String department;
String teacherid;
Teacher(String name,String gender,String address,int age,int empid,String companyName,String qualification,int salary,String subject,String department,String teacherid)
{
super(name,gender,address,age,empid,companyName,qualification,salary);
this.subject=subject;
this.department=department;
this.teacherid=teacherid;
}
void display()
{
System.out.println("Name: "+name);
System.out.println("Gender: "+gender);
System.out.println("Adrress: "+address);
System.out.println("Age: "+age);
System.out.println("EmpId: "+empid);
System.out.println("Company: "+companyName);
System.out.println("Qualification: "+qualification);
System.out.println("Salary: "+salary);
System.out.println("Subject: "+subject);
System.out.println("Department: "+department);
System.out.println("TeacherId: "+teacherid);
}
}
public class co3_3
{
public static void main(String[]args)
{
Teacher[]teachers=new Teacher[2];
teachers[0]=new Teacher("Amal","male","vadakara",32,1001,"eduport","msc",45000,"maths","science","t101");
teachers[1]=new Teacher("Shahana","female","calicut",29,1002,"xylem","phd",45000,"physics","science","t103");
teachers[0].display();
teachers[1].display();
}
}



