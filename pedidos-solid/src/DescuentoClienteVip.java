package src;

public class DescuentoClienteVip implements PoliticaDescuento {

    @Override
    public double aplicarDescuento(double total) {
        return total * 0.85;
    }
}