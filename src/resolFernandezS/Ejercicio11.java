package resolFernandezS;
import java.util.Scanner;
public class Ejercicio11 {
    static int fib(int n){
        if(n<=2) return 1;
        return fib(n-1)+fib(n-2);
    }
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++)
            System.out.print(fib(i)+" ");
    }
}
