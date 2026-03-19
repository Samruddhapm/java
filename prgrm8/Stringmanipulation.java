public class Stringmanipulation
{
public static void main(String[]args)
{
String str="Hello,World!";
int length=str.length();
System.out.println("Length: "+length);
String uppercase=str.toUpperCase();
System.out.println("UPPERCASE: "+uppercase);
String lowercase=str.toLowerCase();
System.out.println("LowercaseE: "+lowercase);
String replaced=str.replace('o','x');
System.out.println("Replaced: "+replaced);
String substring=str.substring(7,12);
System.out.println("Substring: "+substring);
boolean startsWith=str.startsWith("HELLO");
System.out.println("starts with 'Hello':"+startsWith);
boolean endsWith=str.endsWith("World");
System.out.println("Ends with 'World!':"+ endsWith);
String trimmed="Hello,World!".trim();
System.out.println("Trimmed:"+trimmed);
}
}
