import java.util.*;
public class EndToN {
    public static void printNumbers(int n){
        if(n > 0){
            printNumbers(n - 1);
            System.out.println(n);
        }
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        printNumbers(n);
        sc.close();
    
    }
}