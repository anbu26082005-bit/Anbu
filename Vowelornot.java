import java.io.*;
import java.util.*;
public class Vowelornot{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
char ch = sc.nextLine().charAt(0);
if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
System.out.println("The entered character is "+ch);
if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
System.out.println(ch+" is an vowel");
}
else{
System.out.println(ch+ " is an consonant");
}
}
else{
System.out.println(ch+" is not an alphabet");
}
}
}