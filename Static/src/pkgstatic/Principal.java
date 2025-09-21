/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkgstatic;

/**
 *
 * @author rivar
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Auto a1 = new Auto("sfdjaefj", "Renault", 323232, "Verde");
        Auto a2 = new Auto("fefefefe", "Ferrari", 234234, "Negro");
        Auto a3 = new Auto("casokef", "omda", 2342342, "palteado");
        Auto a4 = new Auto("wedwedw", "peugeot",234234234, "lila");
        
        System.out.println(a1.precioPromocional());
        System.out.println(a2.precioPromocional());
        System.out.println(a3.precioPromocional());
        System.out.println(a4.precioPromocional());
        
        Auto.anularDescuento();
        System.out.println(" ");
        
        System.out.println(a1.precioPromocional());
        System.out.println(a2.precioPromocional());
        System.out.println(a3.precioPromocional());
        System.out.println(a4.precioPromocional());
        
        
        
        
    }
    
}
