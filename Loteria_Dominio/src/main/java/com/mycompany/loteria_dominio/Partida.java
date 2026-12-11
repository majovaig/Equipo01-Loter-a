package com.mycompany.loteria_dominio;

import com.mycompany.loteria_comun.enums.EstadoPartida;
import com.mycompany.loteria_comun.enums.NombreAccion;
import com.mycompany.loteria_comun.enums.TipoMensaje;
import dtos.CartaDTO;
import dtos.CatalogoCartasDTO;
import dtos.DominioDTO;
import dtos.JugadorDTO;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Blackboard de la partida.
 */
class Partida {
    
    private final List<Jugador> jugadores = new ArrayList<>();
    private final List<Accion> acciones = new ArrayList<>();
    private final List<IObserverDominio> suscriptores = new ArrayList<>();
    private Jugador ganador;
    private DominioDTO dominio;
    private final Mazo mazo;
    private final MazoTirado tirado;
    private boolean terminada;
    private EstadoPartida estado = EstadoPartida.SELECCIONANDO_CARTAS;
    private String ultimoError = "";
    private Long idJugadorError;
    private CatalogoCartas cartas;
    
    public Partida() {
        List<Tarjeta> tarjetas = CatalogoLoteria.todas();
        this.mazo = new Mazo(tarjetas);
        this.cartas = new CatalogoCartas(tarjetas);
        this.tirado = new MazoTirado();
        this.acciones.addAll(CatalogoLoteria.accionesPorDefecto());
        actualizarDominioDTO();
    }

    public Partida(List<Jugador> jugadoresIniciales) {
        this();
        if (jugadoresIniciales != null) {
            this.jugadores.addAll(jugadoresIniciales);
        }
        actualizarDominioDTO();
    }

    public synchronized void agregarJugador(Jugador j) {
        if (j != null) {
            jugadores.add(j);
            actualizarDominioDTO();
            this.dominio.setTipoEvento(TipoMensaje.JUGADOR_REGISTRADO);
            notificarATodos();
        }
    }

    // xq recibe dtos?????
    public synchronized void registrarJugador(dtos.JugadorDTO dto) {
        if (dto == null) {
            return;
        }
        long id = dto.getId() != null ? dto.getId() : (long) (jugadores.size() + 1);
        Jugador existente = getJugador(id);
        if (existente != null) {
            existente.setActivo(true);
            actualizarDominioDTO();
            notificar();
            return;
        }
        String nombre = dto.getNombre() != null && !dto.getNombre().isBlank()
                ? dto.getNombre()
                : "Jugador " + id;
        String imagen = dto.getImagen() != null ? dto.getImagen() : "avatar_" + id;
        Jugador nuevo = new Jugador(id, nombre, imagen);
        jugadores.add(nuevo);
        ultimoError = "";
        idJugadorError = null;
        actualizarDominioDTO();
        this.dominio.setTipoEvento(TipoMensaje.JUGADOR_REGISTRADO);
        notificarATodos();
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public List<Accion> getAcciones() {
        return acciones;
    }

    public Jugador getGanador() {
        return ganador;
    }

    public boolean isTerminada() {
        return terminada;
    }

    public EstadoPartida getEstado() {
        return estado;
    }

    public Tarjeta getUltimaTarjeta() {
        return tirado.getUltimaTarjeta();
    }
    
    public synchronized void suscribir(IObserverDominio s) {
        if (s != null && !suscriptores.contains(s)) {
            suscriptores.add(s);
        }
    }
    
    public synchronized Tarjeta sacarTarjeta() {
        if (mazo.estaVacio()) {
            terminarPartida();
            this.dominio.setTipoEvento(TipoMensaje.PARTIDA_TERMINADA);
            return null;
        }
        Tarjeta t = mazo.getTarjetaRandom();
        mazo.removeTarjeta(t);
        tirado.addTarjetaMazo(t);
        ultimoError = "";
        idJugadorError = null;
        actualizarDominioDTO();
        this.dominio.setTipoEvento(TipoMensaje.TARJETA_TIRADA);
        notificarATodos();
        return t;
    }
    
    private void notificar() {
        for (IObserverDominio s : suscriptores) {
            s.alCambiarEstado(dominio);
        }
    }
    
    private void notificarATodos(){
        dominio.setJugadorNotificado(null);
        notificar();
    }
    
    private synchronized void notificarA(Jugador j){
        if(j == null){
            notificarATodos();
            return;
        }
        dominio.setJugadorNotificado(MapperDominio.aJugadorDTO(j));
        notificar();
        
    }
    
    public Jugador getJugador(Long id) {
        if (id == null) return null;
        for (Jugador j : jugadores) {
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }
    
    public synchronized void reclamarAccion(NombreAccion accion, Long idJugador) {
        Accion accionReclamada = null;
        for (Accion a : acciones) {
            if (a.getNombre() == accion) {
                accionReclamada = a;
                break;
            }
        }
        Jugador j = getJugador(idJugador);
        boolean exito = false;

        if (accionReclamada != null && !accionReclamada.isRealized()) {
            if (j != null && j.reclamarAccion(accionReclamada)) {
                String nombreJugada = switch (accionReclamada.getNombre()) {
                    case LINEA ->
                        "Chorro";
                    case CUATRO_ESQUINAS ->
                        "Cuatro Esquinas";
                    case CENTRO ->
                        "Centro";
                    case LLENA ->
                        "Llena";
                };
                ultimoError = j.getNombre() + " reclamó " + nombreJugada
                        + " (+" + accionReclamada.getPuntaje() + " pts)";
                idJugadorError = null;
                exito = true;
                if (accionReclamada.getNombre() == NombreAccion.LLENA) {
                    ganador = j;
                    j.setGanador();
                    marcarTerminada();
                }
            } else {
                ultimoError = "No cumples con el patrón requerido para esa jugada.";
                idJugadorError = idJugador;
            }
        } else {
            ultimoError = "Esa jugada ya fue reclamada o no está disponible.";
            idJugadorError = idJugador;
        }

        actualizarDominioDTO();

        if (exito) {
            if (terminada) {
                this.dominio.setTipoEvento(TipoMensaje.PARTIDA_TERMINADA);
            } else {
                this.dominio.setTipoEvento(TipoMensaje.ACCION_RECLAMADA);
            }
            this.dominio.setJugadorNotificado(MapperDominio.aJugadorDTO(j));
            notificar();
        } else {
            this.dominio.setTipoEvento(TipoMensaje.ERROR);
            notificarA(j);
        }
    }
    
    public synchronized void marcarCasilla(Long idCasilla, Long idJugador) {
        Tarjeta t = tirado.getUltimaTarjeta();
        Jugador j = getJugador(idJugador);
        boolean exito = false;

        if (j != null && t != null && idCasilla != null) {
            exito = j.marcarCasilla(idCasilla, t);
            if (exito) {
                ultimoError = "";
                idJugadorError = null;
            } else {
                ultimoError = "La casilla seleccionada no coincide con la tarjeta cantada.";
                idJugadorError = idJugador;
            }
        } else {
            ultimoError = "Aún no hay una tarjeta cantada válida para marcar.";
            idJugadorError = idJugador;
        }

        actualizarDominioDTO();

        if (exito) {
            this.dominio.setTipoEvento(TipoMensaje.CASILLA_MARCADA);
            this.dominio.setJugadorNotificado(MapperDominio.aJugadorDTO(j));
            notificar(); 
        } else {
            this.dominio.setTipoEvento(TipoMensaje.ERROR);
            notificarA(j);
        }
    }
    
    public synchronized void terminarPartida() {
        marcarTerminada();
        actualizarDominioDTO();
        this.dominio.setTipoEvento(TipoMensaje.PARTIDA_TERMINADA);
        notificarATodos();
    }
    
    private void marcarTerminada(){
        this.terminada = true;
        this.estado = EstadoPartida.TERMINADA;
    }

    private void actualizarDominioDTO() {
        this.dominio = MapperDominio.aDominioDTO(this, tirado.getUltimaTarjeta(), ultimoError, terminada);
        List<JugadorDTO> js = new ArrayList<>();
        for(Jugador j : jugadores){
            js.add(MapperDominio.aJugadorDTO(j));
        }
        this.dominio.setJugadores(js);
        if (this.dominio != null) {
            this.dominio.setIdJugadorError(idJugadorError);
        }
    }
    
    public synchronized void seleccionarCarta(Long idCarta, Long idJugador) {
        Jugador j = getJugador(idJugador);
        if (j == null) {
            ultimoError = "Fallo para poder reconocer al jugador.";
            idJugadorError = idJugador;
            actualizarDominioDTO();
            this.dominio.setTipoEvento(TipoMensaje.ERROR);
            notificarATodos();
            return;
        }
        Carta c = cartas.getCarta(idCarta);
        if (c == null) {
            ultimoError = "No se pudo seleccionar la carta.";
            idJugadorError = idJugador;
            actualizarDominioDTO();
            this.dominio.setTipoEvento(TipoMensaje.ERROR);
            notificarA(j);
            return;
        }
        j.seleccionarCarta(c);
        ultimoError = "";
        idJugadorError = null;

        boolean todasListas = true;
        for (Jugador jugador : jugadores) {
            if (!jugador.isCartaSeleccionada()) {
                todasListas = false;
                break;
            }
        }
        if (todasListas) {
            estado = EstadoPartida.EN_CURSO;
            mazo.barajar();
        } else {
            estado = EstadoPartida.SELECCIONANDO_CARTAS;
        }
        actualizarDominioDTO();
        if (todasListas) {
            this.dominio.setTipoEvento(TipoMensaje.PARTIDA_ARRANCADA);
            notificarATodos();
        } else {
            this.dominio.setTipoEvento(TipoMensaje.CARTA_ASIGNADA);
            notificarA(j);
        }
    }
    
    public void getCatalogo(Long idJugador){
        Jugador j = getJugador(idJugador);
        if(j == null){
            ultimoError = "Este jugador no está en la partida!";
            idJugadorError = idJugador;
            actualizarDominioDTO();
            this.dominio.setTipoEvento(TipoMensaje.ERROR);
            notificarA(j);
            return;
        }
        List<CartaDTO> catalogo = new ArrayList<>();
        for(Carta c : cartas.getCartas()){
            catalogo.add(MapperDominio.aCartaDTO(c));
        }
        actualizarDominioDTO();
        this.dominio.setTipoEvento(TipoMensaje.CATALOGO_DEVUELTO);
        CatalogoCartasDTO dto = new CatalogoCartasDTO();
        dto.setCartas(catalogo);
        this.dominio.setCatalogo(dto);
        notificarA(j);
    }
}
