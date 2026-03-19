import java.util.*;
import java.util.Arrays;
public class Sort
{
public static void main(String[]args)
{
Scanner scanner=new Scanner(System.in);
System.out.println("Enter the number of strings:\n");
int n=scanner.nextInt();
String[]strings=new String[n];
System.out.println("Enter the string:\n");
for(int i=0;i<n;i++)
{
strings[i]=scanner.next();
}
Arrays.sort(strings);
System.out.println("\nsorted strings:");
for(String str:strings)
{
System.out.println(str);
}
scanner.close();
}
}
