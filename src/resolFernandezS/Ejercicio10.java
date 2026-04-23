package resolFernandezS;
import java.util.Scanner;
public class Ejercicio10 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        String p = sc.nextLine();
        int may=0,min=0,num=0;
        for(char c:p.toCharArray()){
            if(Character.isUpperCase(c)) may++;
            else if(Character.isLowerCase(c)) min++;
            else if(Character.isDigit(c)) num++;
        }
        if(p.length()>=8 && may>=2 && min>=3 && num>=2)
            System.out.println("Segura");
        else System.out.println("No segura");
    }
}
