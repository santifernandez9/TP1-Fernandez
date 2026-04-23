package resolFernandezS;
import java.util.Scanner;
public class Ejercicio9 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] w = s.trim().split("[\s,.;:]+");
        System.out.println(w.length);
    }
}
