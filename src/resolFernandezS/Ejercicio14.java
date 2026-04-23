package resolFernandezS;
import java.util.*;
public class Ejercicio14 {
    public static void ejecutar(){
        int[][] m = {
            {1,2,0,3,0,7},
            {0,0,0,0},
            {0,6,9,8,0,9,6},
            {0,0,0,0,7,9,0,0},
            {0,0,0,0,0},
            {8,7,0,8,9,0,8}
        };
        for(int[] row:m){
            List<Integer> l=new ArrayList<>();
            for(int x:row) if(x!=0) l.add(x);
            if(!l.isEmpty()){
                for(int x:l) System.out.print(x+" ");
                System.out.println();
            }
        }
    }
}
