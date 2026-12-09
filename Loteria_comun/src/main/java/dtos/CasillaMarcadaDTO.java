/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import com.mycompany.loteria_comun.enums.TipoMensaje;

/**
 *
 * @author maria
 */
public class CasillaMarcadaDTO extends MensajeDTO {
    
    private JugadorDTO jugador;
    
    public CasillaMarcadaDTO(){}
    
    public CasillaMarcadaDTO(JugadorDTO j){
        this.jugador = j;
    }
    
    public CasillaMarcadaDTO(TipoMensaje tipoMensaje, String detalleMensaje, JugadorDTO j) {
        super(tipoMensaje, detalleMensaje);
        this.jugador = j;
    }

    public JugadorDTO getJugador() {
        return jugador;
    }

    public void setJugador(JugadorDTO j) {
        this.jugador = j;
    }
}
