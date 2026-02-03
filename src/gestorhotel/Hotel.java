package gestorhotel;

public class Hotel {

         private String nome;
         private Quarto[] quartos;
         private int contador;

         public Hotel(String nome, int capacidade) {
                  this.nome = nome;
                  quartos = new Quarto[capacidade];
                  contador = 0;
         }

         public void adicionarQuarto(Quarto q) {
                  if (contador < quartos.length) {
                           quartos[contador] = q;
                           contador++;
                  } else {
                           System.out.println("Não é possivel adicionar mais quartos! Capacidade maxima atingida");
                  }
         }

         public void listarTodos() {
                  System.out.println("=== Todos os quartos do " + nome + " ===");
                  for (int i = 0; i < contador; i++) {
                           quartos[i].mostrarInfo();
                  }
         }

         public void listarDisponiveis() {
                  System.out.println("=== Todos os quartos do " + nome + " ===");
                  for (int i = 0; i < contador; i++) {
                           if (!quartos[i].isOcupado()) {
                                    quartos[i].mostrarInfo();
                           }
                  }
         }

         public void listarOcupados() {
                  System.out.println("=== Todos os quartos do " + nome + " ===");
                  for (int i = 0; i < contador; i++) {
                           if (quartos[i].isOcupado()) {
                                    quartos[i].mostrarInfo();
                           }
                  }
         }

         public void reservarQuarto(int numero) {
                  for (int i = 0; i < contador; i++) {
                           if (quartos[i].getNumero() == numero) {
                                    quartos[i].reservar();
                                    return;
                           }
                  }
                  System.out.println("Quarto nao encontrado");
         }

         public void libertarQuarto(int numero) {
                  for (int i = 0; i < contador; i++) {
                           if (quartos[i].getNumero() == numero) {
                                    quartos[i].libertar();
                                    return;
                           }
                  }
                  System.out.println("Quarto nao encontrado");
         }

         public int calcularTotalOcupados() {
                  int totalOcupados = 0;
                  for (int i = 0; i < contador; i++) {
                           if (quartos[i].isOcupado()) {
                                    totalOcupados++;
                           }
                  }
                  return totalOcupados;
         }
         
         public double calcularTotalFaturado() {
                  double totalFaturado = 0;
                  for (int i = 0; i < contador; i++) {
                           if (quartos[i].isOcupado()) {
                                    totalFaturado = totalFaturado + quartos[i].getPreco();
                           }
                  }
                  return totalFaturado;
         }
         
}
