package resolFernandezS;
import java.util.*;
public class Ejercicio6 {
    public static void ejecutar(){
        int num = new Random().nextInt(100)+1;
        Scanner sc = new Scanner(System.in);
        int x;
        do{
            x = sc.nextInt();
            if(x<num) System.out.println("Más alto");
            else if(x>num) System.out.println("Más bajo");
        }while(x!=num);
        System.out.println("Correcto");
    }
}
