/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestorhotel;

/**
 *
 * @author Miguel
 */
public class QuartoDuplo extends Quarto{

         public QuartoDuplo(int numero, boolean ocupado) {
                  super(numero, ocupado);
         }
         
         @Override
         public double getPreco(){
                  return 80.0;
         }
         
         @Override
         public String getTipo(){
                  return "Quarto Duplo";
         }
}
