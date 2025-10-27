package padroescomportamentais.state;

public class PedidoEstadoNovo extends PedidoEstado {

    private PedidoEstadoNovo() {}
    private static final PedidoEstadoNovo instance = new PedidoEstadoNovo();

    public static PedidoEstadoNovo getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Novo";
    }

    @Override
    public boolean pagar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoPago.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Pedido pedido) {
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        return true;
    }
}
