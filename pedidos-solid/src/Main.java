package src;

public class Main {

    public static void main(String[] args) {

        PedidosRepository repository = new PedidosRepository() {
            @Override
            public void guardar(Pedido pedido) {
                System.out.println("Pedido guardado");
            }
        };

        NotificadorPedido notificador = new NotificadorPedido() {
            @Override
            public void notificar(String mensaje) {
                System.out.println(mensaje);
            }
        };

        PoliticaDescuento descuento =
                new DescuentoClienteVip();

        ProcesarPedidoService servicio =
                new ProcesarPedidoService(
                        repository,
                        notificador,
                        descuento);

        Pedido pedido =
                new Pedido("Daniel", 100000);

        servicio.procesar(pedido);
    }
}