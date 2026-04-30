
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Pomuch 9
 */
public class Descuento_mame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner cin = new Scanner(System.in); 
    
        // Declarar variable
        int total, descuento, cant_to;
       
        System.out.print("teclee el total de la compra");
        total = cin.nextInt();
        
        // Proceso
        descuento = (int) (total*0.15);
        cant_to = (int)(total-descuento);
       
        
        // Salida 
        System.out.println("el precio final es:" + cant_to);
    }
    
}
