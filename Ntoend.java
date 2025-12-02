import java.util.*;
public class Ntoend {
    public static void printNumbers(int n){
        if(n > 0){
            System.out.println(n);
            printNumbers(n - 1);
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