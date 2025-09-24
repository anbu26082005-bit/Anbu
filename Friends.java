import java.io.*;
import java.util.*;
public class Friends{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
int na = a/b;
int nb = a%b;
System.out.println("The number of friends in each team : "+na);
System.out.println("The number of friends left out : "+nb);
}
}