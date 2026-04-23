package resolFernandezS;
import java.util.Scanner;
public class Ejercicio5 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String r = new StringBuilder(s).reverse().toString();
        System.out.println(s.equalsIgnoreCase(r)?"Es palindromo":"No es palindromo");
    }
}
