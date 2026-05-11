package alphaquicksort;

/**
 *
 * @author 214609342
 */

import java.util.Random;
import java.util.Arrays; 
import java.util.Scanner; 

public class Alphaquicksort {


    public static void main(String[] args) {
        Alphaquicksort qs = new Alphaquicksort(); 
        Scanner sc = new Scanner(System.in);
        int n; 
        System.out.println("Ingrese el tamaño del arreglo");
        n=sc.nextInt(); 
        int vec[]=new int[n]; 
           
        
        for(int i=0;i<vec.length;i++){
            System.out.println("Ingrese los datos en "+(i+1));
            vec[i]=sc.nextInt();  
            
        }//Fin del for
        System.out.println(Arrays.toString(vec));
        
        
        System.out.println("Orden");
        qs.quicksort(vec); 
        System.out.println(Arrays.toString(vec));
        
        
    }//Fin del menú
    


    
    public void quicksort(int a[]){
        quicksort(a,0,a.length-1); 
    
    }//Fin caso de obtención de datos
    /*@arg Método para realizar el ordenamiento*/
    
    private void quicksort(int a[],int min, int max){
        if(min<max+1){//Realia una comparación por si el caso mínimo es realmente mínimo
             int p=part(a,min,max); 
             quicksort(a,min,p-1);
             quicksort(a,p+1,max);
      }
    }//Fin del método
    /*@param Método para mover los valores de lugar*/
    private void move(int a[],int aux1, int aux2){
        int tempo=a[aux1]; 
        a[aux1]=a[aux2]; 
        a[aux2]=tempo; 
    }//Fin del método
    /*@arg Método para la obtención del pivote usando la librería java.util.Random*/
    private int getPiv(int min, int max){
        Random rm=new Random(); 
        return rm.nextInt((max-min)+1)+min;
    }//Fin del método 
    
    /*@arg Método para realizar la partición*/
    private int part(int a[],int min, int max){
        move(a,min,getPiv(min,max));
        int limite=min+1;
        for(int i=limite;i<=max;i++){
            if(a[i]<a[min]){
                move(a,i,limite++); 
            }//Fin del if
        }//Fin del for
        move(a,min,limite-1); 
        return limite-1; 
    }//Fin del método
    


    
}//Fin del programa


