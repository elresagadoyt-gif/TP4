package ej6.tp4;
import java.util.Scanner;
public class EJ6TP4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int []p1= new int[10];
    int pos=0;
    int neg=0;
    int nulo=0;
        for(int i=0;i<=9;i++){
            System.out.println("Ponga su numero");
            p1[i] = scanner.nextInt();
        
        }
        for (int i=0;i<=9;i++){
         if(p1[i]>0){
         pos++;
         }
         else if(p1[i]==0){
         nulo++;
         }
         else if(p1[i]<0){
         neg++;
         }
         System.out.println("Positivos");
           System.out.println(pos);
           System.out.println("Negativos");
             System.out.println(neg);
             System.out.println("Nulos");
               System.out.println(nulo);
        }
    }
    
}

