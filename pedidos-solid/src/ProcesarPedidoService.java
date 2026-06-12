package src;

public class ProcesarPedidoService implements ProcesarPedidoUseCase {

    private PedidosRepository repository;
    private NotificadorPedido notificador;
    private PoliticaDescuento descuento;

    public ProcesarPedidoService(
            PedidosRepository repository,
            NotificadorPedido notificador,
            PoliticaDescuento descuento) {

        this.repository = repository;
        this.notificador = notificador;
        this.descuento = descuento;
    }

    @Override
    public void procesar(Pedido pedido) {

        double totalFinal =
                descuento.aplicarDescuento(
                        pedido.getTotal());

        repository.guardar(pedido);

        notificador.notificar(
                "Total con descuento: $" + totalFinal);
    }

    @Override
    public void procesar1(Pedido pedido) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'procesar1'");
    }
}