package resolFernandezS;
import java.util.Scanner;
public class Ejercicio8 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        int op = sc.nextInt();
        double t = sc.nextDouble();
        if(op==1) System.out.println((t*9/5)+32);
        else System.out.println((t-32)*5/9);
    }
}
