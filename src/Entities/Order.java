package Entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private LocalDateTime moment;
    private OrderStatus status;
    private Client client;


    private List<OrderItem> items = new ArrayList<>();

    public Order(){}
    public Order(LocalDateTime moment, OrderStatus status, Client client){
        this.moment = moment;
        this.status = status;
        this.client = client;
    }
    public LocalDateTime getMoment(){
        return moment;
    }
    public void setMoment(LocalDateTime moment) {
        this.moment = moment;
    }

    public OrderStatus getStatus(){
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Client getClient(){
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }

    public void addItem(OrderItem item){
        items.add(item);
    }
    public void removeItem(OrderItem item){
        items.remove(item);
    }
    public Double total(){
        double total = 0;
        for (OrderItem c : items){
            total += c.subTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = moment.format(formatador);
        StringBuilder sb = new StringBuilder();
        sb.append("Order moment: " + dataFormatada + "\n");
        sb.append("Order status: " + status + "\n");
        sb.append("Client: " + client + "\n");
        sb.append("Order items:\n");

        for (OrderItem oi : items) {
            sb.append(oi.toString()+ "\n");
        }
        sb.append("Total price: $" + String.format("%.2f", total()) + "\n");
        return sb.toString();
    }
}
