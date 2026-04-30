

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Pomuch 9
 */
public class Area_cmame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner cin = new Scanner (System.in);
    
       // Declarar variable
       int r,Area_c;
        
       System.out.print("Teclee el radio del circulo: ");
       r = cin.nextInt();
    
       // Proceso
       Area_c =(int)(3.1416* r * r);
               
         // Salida
       System.out.println("El area del circulo es: " + Area_c);
    }

   
}