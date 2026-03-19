public class area
{
public double areaa(double r)
{
return Math.PI*r*r;
}
public double areaa(double l,double w)
{
return l*w;
}
public double areaa(int b,int h)
{
return 0.5*b*h;
}
public int areaa(int l)
{
return l*l;
}
public static void main(String[]args)
{
area obj=new area();
System.out.println("Area of circle r=5: "+obj.areaa(5,0));
System.out.println("Area of rectangle(3,4): "+obj.areaa(3.0,4.0));
System.out.println("Area of triangle(4,3): "+obj.areaa(4,3));
System.out.println("Area of square(8): "+obj.areaa(5));
}
}
