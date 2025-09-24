import java.io.*;
import java.util.*;
public class rockpaperscissor{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
String s = sc.next();
System.out.println("The entered is "+s);
if (s.equals("Scissors")) System.out.println("Rock\nYou lose");
else if(s.equals("Paper")) System.out.println("Scissors\nYou lose");
else System.out.println("Paper\nYou lose");
}
}