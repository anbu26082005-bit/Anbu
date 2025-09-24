import java.util.*;
public class summa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();  
	int totalArea = 4;         
	System.out.print(totalArea); 
        for (int i = 1; i < n; i++) {
            totalArea += i * i;  
            System.out.print(" " + totalArea);
        }
    }
}
