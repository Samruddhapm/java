
class Product
{
 int pcode;
 String pname;
 int price;
 Product(int pcode,String pname,int price)
 {
  this.pcode=pcode;
  this.pname=pname;
  this.price=price;
 }
public static void main(String[]args)
{
 Product p1=new Product(1,"Lap",120); 
 Product p2=new Product(2,"Tv",150); 
 Product p3=new Product(1,"mobile",160); 
 if(p1.price<p2.price&&p1.price<p3.price)
 {
  System.out.println("Lowest price product is \n"+"product name:"+p1.pname+"\nproduct price"+p1.price);
 }
 else if(p2.price<p1.price&&p1.price<p3.price)
 {
  System.out.println("Lowest price product is \n"+"product name:"+p2.pname+"\nproduct price"+p2.price);
 }
 else
 {
  System.out.println("Lowest price product is \n"+"product name:"+p3.pname+"\nproduct price"+p3.price);
 }
 }
 }
