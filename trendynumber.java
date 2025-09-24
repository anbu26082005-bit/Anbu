import java.io.*;
import java.util.*;
public class trendynumber{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
System.out.println("The entered number is "+n);
if (n>=100 && n<=999){
int mid = (n/10)%10;
if (mid%3==0){
System.out.println(n+" is a trendy number");
}
else{
System.out.println(n+" is not a trendy number");
}
}
else{
System.out.println("Invalid number");
}
}
}