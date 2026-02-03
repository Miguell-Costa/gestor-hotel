/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestorhotel;

/**
 *
 * @author Miguel
 */
public class GestorHotel {
    public static void main(String[] args) {

        // Criar hotel com capacidade para 10 quartos
        Hotel hotel = new Hotel("Hotel Real", 10);

        // Criar alguns quartos
        Quarto q1 = new QuartoSimples(101, false);
        Quarto q2 = new QuartoDuplo(201, false);
        Quarto q3 = new Suite(301, false);

        // Adicionar ao hotel
        hotel.adicionarQuarto(q1);
        hotel.adicionarQuarto(q2);
        hotel.adicionarQuarto(q3);

        // Listar todos os quartos
        System.out.println("---- LISTA INICIAL ----");
        hotel.listarTodos();

        // Reservar um quarto
        System.out.println("\n--- Reservar quarto 201 ---");
        hotel.reservarQuarto(201);

        // Ver estado depois da reserva
        System.out.println("\n---- LISTA APÓS RESERVA ----");
        hotel.listarTodos();

        // Tentar reservar um que já está ocupado
        System.out.println("\n--- Tentar reservar novamente o 201 ---");
        hotel.reservarQuarto(201);

        // Libertar o quarto
        System.out.println("\n--- Libertar quarto 201 ---");
        hotel.libertarQuarto(201);

        // Ver estado final
        System.out.println("\n---- LISTA FINAL ----");
        hotel.listarTodos();
    }
}
