# Projeto: Sistema de Gerenciamento de Pedidos

Este projeto de console é um exercício do curso de Java do professor Nélio Alves, projetado para aplicar conceitos avançados de Programação Orientada a Objetos (POO), como associação e composição de objetos.

## 📝 Descrição do Problema

O objetivo é criar um programa que leia os dados de um cliente e, em seguida, os dados de um pedido associado a ele. O programa deve ler a quantidade de itens que o pedido contém e, para cada item, ler o nome do produto, seu preço e a quantidade comprada.

Ao final, o sistema deve exibir um sumário completo do pedido, incluindo os dados do cliente, o status e o momento do pedido, a lista de itens com seus subtotais e o valor total do pedido.

## 🚀 Conceitos Praticados

Este projeto foi fundamental para praticar e demonstrar os seguintes conceitos em Java:

* **Composição de Objetos:** A estrutura do projeto é um excelente exemplo de composição. A classe principal **`Order`** é composta por outros objetos:
    * Ela **tem um** objeto **`Client`**.
    * Ela **tem uma lista** de objetos **`OrderItem`**.
    * Cada **`OrderItem`**, por sua vez, **tem um** objeto **`Product`**.
* **Enumerações (Enum):** Utilização de um `enum` **`OrderStatus`** para representar os status possíveis de um pedido (`PENDING_PAYMENT`, `PROCESSING`, `SHIPPED`, `DELIVERED`) de forma segura e controlada.
* **Manipulação de Listas:** Uso de `ArrayList<OrderItem>` para armazenar os itens do pedido, com métodos para adicionar (`addItem`) e remover (`removeItem`) itens da lista.
* **Encapsulamento:** Todas as classes de entidade (`Client`, `Product`, `Order`, `OrderItem`) possuem atributos privados, com acesso controlado por meio de métodos públicos (getters/setters).
* **Manipulação de Datas:** Uso das classes `LocalDate` e `DateTimeFormatter` para registrar e formatar a data de nascimento do cliente e o momento do pedido.
* **Classe `StringBuilder`:** Utilização de `StringBuilder` no método `toString` da classe `Order` para construir a string do sumário do pedido de forma eficiente.

## 💻 Tecnologias Utilizadas

* **Linguagem:** Java
* **Bibliotecas:** `java.time` para manipulação de datas.
* **IDE:** IntelliJ IDEA

## ▶️ Como Executar o Projeto

1.  Clone o repositório.
2.  Navegue até o diretório do projeto.
3.  Abra o projeto em sua IDE e execute o método `main` na classe **`Program.java`**. O programa solicitará os dados do cliente e do pedido via console.

## サンプル Exemplo de Uso

Abaixo, um exemplo da sequência de interação com o programa no console:

```
Enter client data:
Name: Alex Green
Email: alex@gmail.com
Birth date (DD/MM/YYYY): 15/03/1985

Enter order data:
Status: PROCESSING
How many items to this order? 2

Enter #1 item data:
Product name: TV
Product price: 1000.00
Quantity: 1

Enter #2 item data:
Product name: Mouse
Product price: 40.00
Quantity: 2

ORDER SUMMARY:
Order moment: 10/10/2025 01:55:00
Order status: PROCESSING
Client: Alex Green (15/03/1985) - alex@gmail.com
Order items:
TV, $1000.00, Quantity: 1, Subtotal: $1000.00
Mouse, $40.00, Quantity: 2, Subtotal: $80.00
Total price: $1080.00
```
