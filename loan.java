import java.io.*;
import java.util.*;
public class loan{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int p = sc.nextInt();
int n = sc.nextInt();
int r = sc.nextInt();
int si = (p*n*r)/100;
int amt = si + p;
int dis = (si*2)/100;
int famt = amt - dis;
System.out.println("Interest = "+si);
System.out.println("Total amount = "+amt);
System.out.println("Discount = "+dis);
System.out.println("Final Settlement amount = "+famt);
}
}