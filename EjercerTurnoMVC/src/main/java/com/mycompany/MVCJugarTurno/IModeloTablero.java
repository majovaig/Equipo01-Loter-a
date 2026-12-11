/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.MVCJugarTurno;

import com.mycompany.loteria_comun.enums.EstadoPartida;
import dtos.AccionDTO;
import dtos.CartaDTO;
import dtos.CasillaDTO;
import dtos.JugadorDTO;
import dtos.TarjetaDTO;

import java.util.List;

/**
 *
 * @author maria
 */
public interface IModeloTablero {

    public void suscribir(IObserverTablero observador);

    public void notificarSubs();

    public TarjetaDTO getTarjetaActual();

    public Integer consultarPuntaje();

    public List<CasillaDTO> getCasillas();

    public String getError();

    public String getNombreJugadorLocal();

    public boolean[][] getMarcadas();

    public List<AccionDTO> getAcciones();

    public int getSegundosRestantes();

    public List<JugadorDTO> getRivales();

    public boolean isPartidaTerminada();

    public String getNombreGanador();
    
    public EstadoPartida getEstadoPartida();
    
    public CartaDTO getCartaJugador();

}
