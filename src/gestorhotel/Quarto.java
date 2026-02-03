/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestorhotel;

/**
 *
 * @author Miguel
 */
public abstract class Quarto {

         protected int numero;
         protected boolean ocupado = false;

         public Quarto(int numero, boolean ocupado) {
                  this.numero = numero;
                  this.ocupado = ocupado;
         }

         public int getNumero() {
                  return numero;
         }

         public void setNumero(int numero) {
                  this.numero = numero;
         }
         
         

         public void reservar() {
                  if (ocupado == false) {
                           ocupado = true;
                           System.out.println("Quarto reservado com sucesso");
                  } else {
                           System.out.println("Erro! Quarto já reservado");
                  }
         }

         public void libertar() {
                  if (ocupado == true) {
                           ocupado = false;
                           System.out.println("Quarto libertado com sucesso");
                  } else {
                           System.out.println("Erro! Quarto já livre");
                  }
         }
         
         public boolean isOcupado(){
                  return ocupado;
         }

         public void mostrarInfo() {
                  System.out.println("Tipo de quarto: " + getTipo());
                  System.out.println("Numero: " + numero);
                  System.out.println("Ocupado: " + (ocupado ? "Sim" : "Não"));
         }

         public abstract double getPreco();

         public abstract String getTipo();
}
