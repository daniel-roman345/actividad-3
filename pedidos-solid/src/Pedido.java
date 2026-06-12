package src;

public class Pedido {

    private String cliente;
    private double total;

    public Pedido(String cliente, double total) {
        this.cliente = cliente;
        this.total = total;
    }

    public String getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }
}