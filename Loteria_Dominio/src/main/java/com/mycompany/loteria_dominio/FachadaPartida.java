package com.mycompany.loteria_dominio;

import com.mycompany.loteria_comun.enums.NombreAccion;
import dtos.CartaDTO;
import dtos.CasillaDTO;
import dtos.CatalogoCartasDTO;
import dtos.JugadorDTO;
import java.util.List;

/**
 * 
 * @author equipo
 */

class FachadaPartida implements IDominio {

    private Partida partida;
    
    public FachadaPartida(Partida partida){
        this.partida = partida;
    }
    
    @Override
    public synchronized void registrarJugador(JugadorDTO jugador) {
        partida.registrarJugador(jugador);
    }

    @Override
    public synchronized void sacarTarjeta() {
        partida.sacarTarjeta();
    }

    @Override
    public synchronized void marcarCasilla(CasillaDTO casilla, JugadorDTO jugador) {
        partida.marcarCasilla(casilla.getId(), jugador.getId());
    }

    @Override
    public synchronized void reclamarAccion(NombreAccion accion, JugadorDTO jugador) {
        partida.reclamarAccion(accion, jugador.getId());
    }
    
    @Override
    public synchronized void suscribir(IObserverDominio s){
        partida.suscribir(s);
    }
    
    @Override
    public synchronized void seleccionarCarta(CartaDTO c, JugadorDTO j){
        partida.seleccionarCarta(c.getId(), j.getId());
    }
    
    @Override
    public synchronized CatalogoCartasDTO getCatalogoCartas(){
        List<CartaDTO> cartas = partida.getCatalogo();
        CatalogoCartasDTO c = new CatalogoCartasDTO();
        c.setCartas(cartas);
        return c;
    }
    
}