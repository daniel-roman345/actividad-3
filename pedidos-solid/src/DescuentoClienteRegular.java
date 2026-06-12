package src;

public class DescuentoClienteRegular implements PoliticaDescuento {

    @Override
    public double aplicarDescuento(double total) {
        return total * 0.95;
    }
}