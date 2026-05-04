import java.util.Arrays;
import java.util.concurrent.Callable;
import models.Results;
import controllers.SortMethods;

public class App {
    public static void main(String[] args) throws Exception {
        
        int size = 200000;
        int[] arreglo = generate(size);
        int[] arreglo2 = arreglo.clone();
        int[] arreglo3 = Arrays.copyOf(arreglo,size); 
        
        SortMethods metodos = new SortMethods();

        
        Callable<Void> funcionBubble = () -> {         //DA instrucciones en vez de ejecutar codigo 
            metodos.sortBubble(arreglo2);
            return null ;
        };

        Results rBubble = BenchMarking.medirTiempo(funcionBubble,"Burbuja", size) ;
        System.out.println(rBubble.getName() + " = " + rBubble.getTime());
        
        Callable<Void> funcionBubbleAvz = () -> {         //DA instrucciones en vez de ejecutar codigo 
            metodos.sortBubbleAvan(arreglo3);
            return null ;
        };

        Results rBubbleAvan = BenchMarking.medirTiempo(funcionBubbleAvz,"Burbuja avanzada", size) ;
        System.out.println(rBubbleAvan.getName() + " = " + rBubbleAvan.getTime());
        

        
    }

    public static  int [] generate (int size){
        int[] array = new int[size];
        for(int i= 0 ; i < size; i++ ){
            int numero = (int)(Math.random()* 10000);
            array[i] = numero;
        }
        return array;

    }
}
