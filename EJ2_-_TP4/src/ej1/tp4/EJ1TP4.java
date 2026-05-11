package ej1.tp4;
import java.util.Scanner;
public class EJ1TP4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int []p1= new int[7];
        int i = 0;
        for(i=0;i<=6;i++){
            System.out.println("Ponga su numero");
            p1[i] = scanner.nextInt();
        
        }
        i=0;
        for (i=0;i<=6;i++){
         System.out.println(p1[i]);
        }
    }
    
}
