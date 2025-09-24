import java.io.*;
import java.util.*;
public class Product{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n1 = sc.nextInt();
int n2 = sc.nextInt();
int product = n1*n2;
int time = (product%12==0)?12:product%12;
System.out.print(time);
}
}