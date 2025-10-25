import java.util.Scanner;

public class EvenOdd{
    public static void main(String[] args) {
        int n = 9; 
        if((n%2==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}
// second method using bitwise operator
public class EvenOdd{
    public static void main(String[] args) {
        int n = 9; 
        if((n&1) == 1){
            System.out.println("Odd");
        }else{
            System.out.println("Even");
        }
    }
}
