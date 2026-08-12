/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arreglosjava;

/**
 *
 * @author USUARIO
 */
public class ArreglosJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] numeros = new int[5];
        utilidades util = new utilidades();
        util.leer(numeros);
        System.out.println("los datos son");
        util.imprimir(numeros);
        System.out.println("los datos multiplicados son ");
        util.multArreglo(numeros, 2);
        util.imprimir(numeros);
        System.out.println("los datos sumados son ");
        util.sumArreglo(numeros, 5);
        util.imprimir(numeros);

    }

}
