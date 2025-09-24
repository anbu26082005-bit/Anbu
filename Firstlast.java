import java.io.*;
import java.util.*;
public class Firstlast{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
n=(n<0)?-n:n;
int f= n/1000;
int l= n%10;
int add=f+l;
System.out.println("The First digit is "+f);
System.out.println("The Last digit is "+l);
System.out.println("The addition of first and last digit is "+add);
}
}