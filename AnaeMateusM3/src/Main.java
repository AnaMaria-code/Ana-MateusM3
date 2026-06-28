import controller.PedidoController;
import view.AcaiView;

public class Main {
    public static void main(String[] args) {
        AcaiView view = new AcaiView();
        PedidoController controller = new PedidoController(view);
        controller.iniciar();
    }
}
