# Gestor de Hotel
## Descrição

Este projeto é uma aplicação em Java que permite gerir um hotel de forma simples. Através de uma interface em linha de comandos, é possível criar quartos, reservar e libertar quartos, listar quartos ocupados e disponíveis, e calcular faturação total.

O projeto utiliza conceitos de POO como classes abstratas, herança e polimorfismo, permitindo diferentes tipos de quartos (Simples, Duplo, Suite) com preços distintos.

---

## Funcionalidades

- Criar um hotel com capacidade definida de quartos

- Adicionar diferentes tipos de quartos:

- Quarto Simples

- Quarto Duplo

- Suite

- Reservar e libertar quartos

- Listar todos os quartos, quartos disponíveis ou ocupados

- Calcular o número total de quartos ocupados

- Calcular o total faturado pelos quartos ocupados

---

### Estrutura de Classes

- Hotel – Gerencia os quartos, reservas e faturação

- Quarto (abstrata) – Define atributos e métodos comuns a todos os tipos de quartos

- QuartoSimples, QuartoDuplo, Suite – Herdam de Quarto e definem preço e tipo específico do quarto

- GestorHotel – Classe principal (Main) para executar o programa e testar funcionalidades

---

## Tecnologias Utilizadas

- Java 

- Programação Orientada a Objetos (POO)

- Console (linha de comando) para interações

