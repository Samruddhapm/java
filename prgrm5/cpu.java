class cpu
{
 int price;
 public cpu(int p)
 {
  this.price=p;
 }
 void display()
 {
  System.out.println("Price of CPU:" +this.price);
  }
 class Processor
 {
  int cores;
  String manufacture;
  
  Processor(int core, String manf)
  {
   this.cores=core;
   this.manufacture=manf;
  }
  void display()
  {
   System.out.printf("No of cores;" +this.cores);
   System.out.printf("Processor manufacture;" +this.manufacture);
   }
  }
  static class Ram
  {
   int memory;
   String manufacture;
   
   Ram(int n,String m)
   {
    this.memory=n;
    this.manufacture=m;
    }
    void display()
    {
     System.out.printf("Memory Size;" +this.memory);
     System.out.printf("Memory manufacture;" +this.manufacture);
   }
  }
  public static void main(String[] args)
  {
   cpu intel=new cpu(23000);
   cpu.Processor p= intel.new Processor(8,"Intel");
   cpu.Ram ram = new Ram(64,"Asus");
   intel.display();
   p.display();
   ram.display();
   }
   }
