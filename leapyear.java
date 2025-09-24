import java.io.*;
import java.util.*;
public class leapyear{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int year = sc.nextInt();
System.out.println("The entered year is "+year);
if ((year%4==0 && year%100==0) || (year%400==0)){
System.out.println("Schedule event");
}
else{
System.out.println("No event this year");
}
}
}