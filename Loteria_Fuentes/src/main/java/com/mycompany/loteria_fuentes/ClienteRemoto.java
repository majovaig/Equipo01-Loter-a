/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loteria_fuentes;

import com.mycompany.loteria_comun.enums.NombreAccion;
import com.mycompany.loteria_comun.enums.TipoMensaje;
import com.mycompany.loteria_dominio.IDominio;
import com.mycompany.loteria_interceptorared.IFuenteEntregable;
import dispatcher.IDispatcher;
import dtos.AccionReclamadaDTO;
import dtos.CartaSeleccionadaDTO;
import dtos.CasillaMarcadaDTO;
import dtos.CatalogoCartasDTO;
import dtos.CatalogoDevueltoDTO;
import dtos.DominioDTO;
import dtos.EstadoActualizadoDTO;
import dtos.GetCatalogoDTO;
import dtos.JugadorDTO;
import dtos.MarcarCasillaDTO;
import dtos.MensajeDTO;
import dtos.PartidaArrancadaDTO;
import dtos.PartidaDTO;
import dtos.PartidaTerminadaDTO;
import dtos.ReclamarAccionDTO;
import dtos.RegistrarJugadorDTO;
import dtos.SeleccionarCartaDTO;
import dtos.TarjetaTiradaDTO;
import serializadora.ISerializadora;

/**
 *
 * @author maria
 */
public class ClienteRemoto extends FuenteConocimiento implements IFuenteNotificable, IFuenteEntregable {
    
    private JugadorDTO jugador;
    private final ISerializadora serializador;
    private IDispatcher dispatcher;
    private MensajeDTO mensajeActual;
    private String ip;
    private int puerto;
    private NombreAccion accionReclamando;
    
    public ClienteRemoto(JugadorDTO j, ISerializadora s, IDominio dominio){
        super(dominio);
        jugador = j;
        serializador = s;
    }
    
    public void setDispatcher(IDispatcher d){
        dispatcher = d;
    }
    
    @Override
    protected void ejecutar(){
        switch (mensajeActual) {
            case RegistrarJugadorDTO reg -> {
                JugadorDTO jugadorEfectivo = resolverJugador(reg.getJugador());
                if (jugadorEfectivo != null) {
                    this.jugador = jugadorEfectivo;
                }
                dominio.registrarJugador(jugadorEfectivo);
            }
            case MarcarCasillaDTO marcar ->
                    dominio.marcarCasilla(marcar.getCasilla(), resolverJugador(marcar.getJugador()));
            case ReclamarAccionDTO reclamar -> {
                    accionReclamando = reclamar.getAccion();
                    dominio.reclamarAccion(accionReclamando, resolverJugador(reclamar.getJugador()));
            }
            case SeleccionarCartaDTO sc -> 
                    dominio.seleccionarCarta(sc.getCarta(), resolverJugador(sc.getJugador()));
            case GetCatalogoDTO gc -> {
                    CatalogoCartasDTO cartas = dominio.getCatalogoCartas(); 
                    CatalogoDevueltoDTO mensaje = new CatalogoDevueltoDTO(TipoMensaje.CATALOGO_DEVUELTO, "Se regresó el catálogo con las cartas del juego.", cartas);
                    byte[] mensajeCrudo = serializador.serializar(mensaje);
                    dispatcher.enviar(mensajeCrudo, ip, puerto);
            }
            case null, default -> {
            }
        }
    }

    private JugadorDTO resolverJugador(JugadorDTO jugadorEvento) {
        return jugadorEvento != null ? jugadorEvento : jugador;
    }
    
    private JugadorDTO obtenerJugadorActualizado(DominioDTO dominio){
        if(dominio.getJugadorNotificado() != null && dominio.getJugadorNotificado().getId().equals(jugador.getId())){
            return dominio.getJugadorNotificado();
        }
        if (dominio.getJugadores() != null) {
            for (JugadorDTO j : dominio.getJugadores()) {
                if (j.getId().equals(jugador.getId())) {
                    return j;
                }
            }
        }
        return jugador;
    }
    
    @Override
    public void notificarCambio(DominioDTO dominio){
        if (dispatcher == null) {
            return;
        }
        PartidaDTO p = dominio.getPartida();
        JugadorDTO j = dominio.getJugadorNotificado();
        TipoMensaje tipoEvento = dominio.getTipoEvento();
        
        boolean esPrivado = (tipoEvento == TipoMensaje.CARTA_ASIGNADA || tipoEvento == TipoMensaje.ERROR);
        if(esPrivado && j != null && !j.getId().equals(jugador.getId())){
            return;
        }
        
        JugadorDTO jugadorActual = obtenerJugadorActualizado(dominio);
        this.jugador = jugadorActual;
            
        MensajeDTO respuesta = switch(dominio.getTipoEvento()) {
            case CARTA_ASIGNADA -> new CartaSeleccionadaDTO(TipoMensaje.CARTA_ASIGNADA, "Carta asignada correctamente", jugador.getDetalle().getCarta(), jugador.getId());
            case ERROR -> new MensajeDTO(TipoMensaje.ERROR, dominio.getMensajeError());
            case CASILLA_MARCADA -> new CasillaMarcadaDTO(TipoMensaje.CASILLA_MARCADA, "Casilla marcada!", dominio.getJugadorNotificado());    
            case PARTIDA_ARRANCADA -> new PartidaArrancadaDTO(TipoMensaje.PARTIDA_ARRANCADA, "La partida ya comenzó.", p);
            case ACCION_RECLAMADA -> new AccionReclamadaDTO(TipoMensaje.ACCION_RECLAMADA, "Acción reclamada correctamente.", accionReclamando, dominio.getJugadorNotificado(), p.getAcciones());
            case PARTIDA_TERMINADA -> new PartidaTerminadaDTO(TipoMensaje.PARTIDA_TERMINADA, "La partida terminó!", dominio.getJugadores());
            case TARJETA_TIRADA -> new TarjetaTiradaDTO(TipoMensaje.TARJETA_TIRADA, "Tarjeta gritada", dominio.getTarjetaActual());
            case null, default -> new EstadoActualizadoDTO(dominio);
            };
        dispatcher.enviar(serializador.serializar(respuesta), ip, puerto);
    }

    @Override
    public void notificarLlegada(byte[] mensaje) {
        mensajeActual = serializador.deserializar(mensaje);
        ejecutar();
    }

    @Override
    public Long getIdJugador() {
        return jugador != null ? jugador.getId() : null;
    }
    
    public void setDestino(String ip, int puerto){
        this.ip = ip;
        this.puerto = puerto;
    }
}
