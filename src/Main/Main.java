/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import Metodo.Metodo;
import javax.swing.*;

public class Main {
    public static void main (String args[]){
    Metodo m = new Metodo();
    int numero,digito;
    
    do{
        numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero de 10 a 999999"));
    }while(numero < 10 || numero > 999999);
            
        do{
         digito = Integer.parseInt(JOptionPane.showInputDialog("Digite um digito para ser conferido: "));
        }while(digito < 0 || digito > 9);    
    
        int resu = m.VerificaDigito(numero, digito);
        System.out.println("HOUVE " + resu + " OCORRENCIAS DO NUMERO " + digito);
    }
}
