/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.doblenumero;

/**
 *
 * @author User
 */
public class DobleNumero {
    //Definir los parametros de entrada
    public static double CalcularDoble (double a){
        //Calcular el doble de un numero
        double doble = a * 2;
        //Retornar el valor
        return doble;
    }
    public static void main(String[] args) {
        //Llamar al metodo o funcion
        double resultado = CalcularDoble(4);
        //Imprimir el resultado 
        System.out.println("El doble del numero es: " + resultado);
    }
}
