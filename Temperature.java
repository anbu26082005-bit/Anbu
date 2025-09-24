import java.io.*;
import java.util.*;
public class Temperature{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int temp = sc.nextInt();
System.out.println("The entered temperature is "+temp);
if (temp > 0){
System.out.println("Safe for outdoor activities");
}
else{
System.out.println("Too cold for outdoor activities");
}
}
}