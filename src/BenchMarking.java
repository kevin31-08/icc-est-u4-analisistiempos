
import java.util.concurrent.Callable;

import javax.naming.spi.DirStateFactory.Result;

import models.Results;



public class BenchMarking {

    public static Results medirTiempo(Callable<Void> funcion , String name , int sample){
        try{
            //Va a calcular tiempo inicio
            long inicio =System.nanoTime();
            //Ejecutar la funcion
            funcion.call();
            //calcular tiempo fin
            long fin = System.nanoTime();
            //Calcular tiempo ejecucion
            double duracion = (fin-inicio) ;
            // devolver resultados
            Results resultados = new Results(duracion,name, sample);
            return resultados;

        } catch(Exception e){
            throw new RuntimeException("Error en la funcion") ;

        }
    }
    
}
