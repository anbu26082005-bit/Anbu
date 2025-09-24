import java.io.*;
import java.util.*;
public class Profit{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
int sp = a*b;
int cp = a*c;
int Profit = (sp-cp)-100;
System.out.println("The Profit is "+Profit);
}
}