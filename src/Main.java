import com.reservas.controller.ReservaController;
import com.reservas.dao.ReservaDAOImpl;
import com.reservas.service.ReservaServiceImpl;
import com.reservas.view.ReservaView;


public class Main {

    public static void main(String[] args) {
        ReservaDAOImpl reservaDAO = new ReservaDAOImpl();
        ReservaServiceImpl reservaService = new ReservaServiceImpl(reservaDAO);
        ReservaView reservaView = new ReservaView();
        ReservaController reservaController = new ReservaController(reservaService, reservaView);

        reservaController.iniciar();
    }
}
