package resolFernandezS;
public class Ejercicio13 {
    public static void ejecutar(){
        String[] nombres = {"Ana","Luis","Pedro"};
        double[][] notas = {{8,7,9},{6,5,7},{9,8,10}};
        for(int i=0;i<3;i++){
            double sum=0;
            for(int j=0;j<3;j++) sum+=notas[i][j];
            System.out.println(nombres[i]+": "+(sum/3));
        }
    }
}
