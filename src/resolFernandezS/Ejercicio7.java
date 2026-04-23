package resolFernandezS;
import java.util.Scanner;
public class Ejercicio7 {
    public static void ejecutar(){
        Scanner sc = new Scanner(System.in);
        int op;
        do{
            System.out.println("1 sumar 2 restar 0 salir");
            op = sc.nextInt();
            if(op==1||op==2){
                int a=sc.nextInt(), b=sc.nextInt();
                System.out.println(op==1?a+b:a-b);
            }
        }while(op!=0);
    }
}
