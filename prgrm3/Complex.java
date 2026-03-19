public class Complex
{
 int real;
 int imaginery;
 public Complex(int real,int imag)
  {
    this.real=real;
    this.imaginery=imag;
  } 
public static Complex sum(Complex c1,Complex c2)
{
Complex temp=new Complex(0,0);
temp.real=c1.real+c2.real;
temp.imaginery=c1.imaginery+c2.imaginery;
return temp;
}
public static void main(String[]args)
{
Complex first=new Complex(1,2);
Complex second=new Complex(32,22);
Complex temp=sum(first,second);
System.out.println("sum is :"+temp.real+"+"+temp.imaginery+"i");
}
}  
