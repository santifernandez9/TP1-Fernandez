package resolFernandezS;
import java.util.Scanner;
public class Ejercicio4 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int c=0;
        for(char ch: s.toCharArray())
            if("aeiou".indexOf(ch)>=0) c++;
        System.out.println("Vocales: "+c);
    }
}
