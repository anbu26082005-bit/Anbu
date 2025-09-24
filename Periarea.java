import java.io.*;
import java.util.*;
public class Periarea{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int l = sc.nextInt();
int b = sc.nextInt();
int p = 2*(l+b);
int a = l*b;
System.out.println("The required length is "+p+" m");
System.out.println("The required area of carpet is "+a+" sqm");
}
}