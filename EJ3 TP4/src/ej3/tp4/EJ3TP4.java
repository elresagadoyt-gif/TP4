package ej3.tp4;
import java.util.Scanner;
public class EJ3TP4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int []p1= new int[10];
        int i = 0;
        for(i=0;i<=9;i++){
            System.out.println("Ponga su numero");
            p1[i] = scanner.nextInt();
        
        }
        for (i=0;i<=9;i=i+2){
          
System.out.println(p1[i]);
            
        }
    }
}