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
public class GetCatalogoDTO extends MensajeDTO {
    
    private static final long serialVersionUID = 1L;
    private JugadorDTO jugador;
    
    public GetCatalogoDTO(){}
    
    public GetCatalogoDTO(TipoMensaje tipo, String detalleMensaje, JugadorDTO j) {
        super(tipo, detalleMensaje);
        this.jugador = j;
    }
    
    public JugadorDTO getJugador(){
        return jugador;
    }
    
    public void setJugador(JugadorDTO j){
        this.jugador = j;
    }
    
}
