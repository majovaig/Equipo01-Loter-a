/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.MVCJugarTurno;

import dtos.AccionDTO;
import dtos.CasillaDTO;

/**
 * Controlador (MVC) del tablero de la lotería.
 *
 * La vista se refresca por el patrón Observer (el modelo notifica a sus observadores
 * con modelo, por lo que el controlador nunca invoca directamente a la vista.
 *
 * Al operar como parte de una Fuente de Conocimiento (MVC) del Blackboard, delega el envío
 * hacia el servidor a través de la abstracción IEnviarAcciones (Inversión de Dependencias), 
 * manteniendo bajo acoplamiento con el Mecanismo de Comunicación.
 *
 * @author Andres
 */
public class ControlTablero {

    private final ModeloTablero modelo;
    private final Runnable alAbandonar;

    /**
     * Crea el controlador solo con el modelo local (modo standalone/mock).
     *
     * @param modelo modelo del tablero (implementación de {@code IModeloTablero})
     * @param alAbandonar
     */
    public ControlTablero(ModeloTablero modelo, Runnable alAbandonar) {
        this.modelo = modelo;
        this.alAbandonar = alAbandonar;
    }

    /**
     * Marca la casilla que el jugador seleccionó en la vista y la despacha al Blackboard remoto.
     *
     * @param casilla casilla seleccionada por el jugador
     */
    public void marcarCasilla(CasillaDTO casilla) {
        modelo.marcarCasilla(casilla);
    }

    /**
     * Reclama el puntaje presionado por el jugador y lo despacha al Blackboard remoto.
     *
     * @param accion acción/patrón a reclamar
     */
    public void reclamarPuntaje(AccionDTO accion) {
        modelo.reclamarPuntaje(accion);
    }

    /**
     * Actualiza los segundos restantes en el modelo.
     *
     * @param segundos segundos restantes
     */
    public void tickTemporizador(int segundos) {
        modelo.setSegundosRestantes(segundos);
    }

    /**
     * Libera los recursos de red cuando el jugador abandona la partida.
     */
    public void abandonarPartida() {
        if(alAbandonar != null) alAbandonar.run();
    }
    
    public void iniciarJuego(){
        modelo.iniciarPartida();
    }
}
