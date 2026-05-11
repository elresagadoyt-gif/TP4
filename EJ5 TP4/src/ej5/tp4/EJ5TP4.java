package ej5.tp4;
public class EJ5TP4 {
    public static void main(String[] args) {
        int []p1= new int[20];
        int j=0;
        for(int i=0;i<=19;i++){
           
            p1[i]=j++;
            j++;
        }
        for (int i=0;i<=19;i++){
         System.out.println(p1[i]);
        }
    }
    
}
