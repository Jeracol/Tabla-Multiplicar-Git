/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tablamultiplicargit;

/**
 *
 * @author pc
 */
public class TablaMultiplicarGit {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int num1 = 7;
        
        System.out.printf ("%nPROGRAMA: MULTIPLICACIÓN%n%n");
        
        for (int i = 0; i <= 10; i++){
            
            int resultado = num1 * i;
        
            System.out.printf ("%n%d * %d = %d%n", num1, i, resultado);
        }
    }
    
}
