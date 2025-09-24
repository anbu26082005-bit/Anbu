import java.io.*;
import java.util.*;
public class Goaltracker{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int s = sc.nextInt();
int d = sc.nextInt();
int n = sc.nextInt();
int rem = s-d;
System.out.println(Math.round((double)rem/n));
}
}