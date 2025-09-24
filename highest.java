import java.io.*;
import java.util.*;
public class highest{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int h1 = sc.nextInt();
int h2 = sc.nextInt();
int h3 = sc.nextInt();
if ((h1>=h2)&&(h1>=h3)){
System.out.println("h1 is the higgest");
}
else if((h2>=h1)&&(h2>=h3)){
System.out.println("h2 is the higgest");
}
else{
System.out.println("h3 is the higgest");
}
}
}