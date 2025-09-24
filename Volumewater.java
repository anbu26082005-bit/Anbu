import java.io.*;
import java.util.*;
public class Volumewater{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int r = sc.nextInt();
int h = sc.nextInt();
double volume = 3.14*r*r*h;
System.out.println("The volume of the water cylinder is " + (int)Math.round(volume));
}
}