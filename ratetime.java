import java.io.*;
import java.util.*;
public class ratetime{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int r1 = sc.nextInt();
int r2 = sc.nextInt();
int t1 = sc.nextInt();
int t2 = sc.nextInt();
int tt2 = t2/60;
if (t2%60!=0){
tt2+=1;
}
if (tt2<=t1){
System.out.println(tt2*r1);
}
else{
System.out.println((r1*t1)+((tt2-t1)*r2));
}
}
}