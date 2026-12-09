package ensamblador;

import com.mycompany.MVCJugarTurno.ControlTablero;
import com.mycompany.MVCJugarTurno.ModeloTablero;
import com.mycompany.MVCJugarTurno.VistaTablero;
import dispatcher.DispatcherFactory;
import dispatcher.IDispatcher;
import dtos.JugadorDTO;
import dtos.PartidaDTO;
import java.io.IOException;
import javax.swing.SwingUtilities;
import mvc.IniciarPartida.ControlInicio;
import mvc.IniciarPartida.ModeloInicio;
import mvc.IniciarPartida.VistaInicio;
import receptor.IReceptorExterno;
import receptor.Receptor;
import serializadora.ISerializadora;
import serializadora.SerializadoraFactory;

/**
 * Ensamblador del lado del Cliente (MVC Jugar Turno)
 * 
 * @author nafbr
 */
public class Ensamblador {
    
    private static class EnrutadorMensajes implements IReceptorExterno {
        private volatile IReceptorExterno actual;
        void setActual(IReceptorExterno r) { actual = r; }
        @Override public void update(byte[] mensaje){
            IReceptorExterno r = actual;
            if(r != null) r.update(mensaje);
        }
    }

    private final EnrutadorMensajes enrutador = new EnrutadorMensajes();
    private IDispatcher dispatcher;
    private ISerializadora serializadora;
    private Receptor receptor;
    private String ip;
    private int puerto;
    private VistaInicio vistaInicio;
    private ControlInicio controlInicio;

    /**
     * Ensambla el subsistema MVC Jugar Turno con el Mecanismo de Comunicación 
     * y la serializadora.
     *
     * @param hostServidor IP o host del servidor Blackboard
     * @param puertoServidor puerto TCP del servidor Blackboard
     * @param puertoLocalCliente puerto local TCP donde escucha este cliente
     */
    public void EnsamblarMVCJugarTurno(
            String hostServidor,
            int puertoServidor,
            int puertoLocalCliente) {

        ip = hostServidor;
        puerto = puertoServidor;
        dispatcher = DispatcherFactory.crear();
        serializadora = SerializadoraFactory.crearSerializadora();
        receptor = new Receptor(puertoLocalCliente, enrutador);
        
        ModeloInicio modelo = new ModeloInicio(serializadora, dispatcher);
        modelo.setDestino(ip, puerto);
        controlInicio = new ControlInicio(modelo, this::iniciarTablero);
        vistaInicio = new VistaInicio(controlInicio);
        modelo.suscribir(vistaInicio);
        enrutador.setActual(modelo);        
    }

    public void iniciar(JugadorDTO jugador) throws IOException {
        receptor.iniciar();
        vistaInicio.mostrarVista(jugador);
    }
    
    public void iniciarTablero(JugadorDTO jugadorConCarta, PartidaDTO p){
        PartidaDTO partidaReal = (p != null) ? p : new PartidaDTO();
        ModeloTablero modelo = new ModeloTablero(jugadorConCarta.getNombre(), jugadorConCarta, p);
        modelo.cargarRivalesDesdePartida();
        modelo.setDestino(ip, puerto);
        modelo.setDispatcher(dispatcher);
        modelo.setSerializadora(serializadora);
        ControlTablero control = new ControlTablero(modelo, this::detener);
        VistaTablero vista = new VistaTablero(modelo, control);
        enrutador.setActual(modelo);
        control.iniciarJuego();
        vista.iniciar();
    }

    public void detener() {
        if (receptor != null) {
            receptor.detener();
        }
    }

    public static void main(String[] args) {
        String hostServidor = args.length > 0 ? args[0] : "localhost";
        int puertoServidor = args.length > 1 ? Integer.parseInt(args[1]) : 7000;
        int puertoLocalCliente = args.length > 2 ? Integer.parseInt(args[2]) : 7001;
        String nombreJugador = args.length > 3 ? args[3] : "Nafitaffyy-" + puertoLocalCliente;
        long idJugador = args.length > 4 ? Long.parseLong(args[4]) : (long) puertoLocalCliente;

        JugadorDTO jugadorLocal = new JugadorDTO(idJugador, nombreJugador, "avatar_local");

        SwingUtilities.invokeLater(() -> {
            Ensamblador ensamblador = new Ensamblador();
            ensamblador.EnsamblarMVCJugarTurno(hostServidor, puertoServidor, puertoLocalCliente);
            try {
                ensamblador.iniciar(jugadorLocal);
            } catch (IOException ex) {
                System.err.println("Error al iniciar cliente MVC: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }
}
