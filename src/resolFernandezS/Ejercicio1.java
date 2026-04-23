package resolFernandezS;
public class Ejercicio1 {
    public static void ejecutar(String[] args) {
        if(args.length > 0)
            System.out.println("Hola " + args[0]);
        else
            System.out.println("No ingresaste nombre");
    }
}
