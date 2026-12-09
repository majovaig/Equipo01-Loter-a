/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import com.mycompany.loteria_comun.enums.TipoMensaje;
import java.util.List;

/**
 *
 * @author maria
 */
public class PartidaTerminadaDTO extends MensajeDTO {
    
   private static final long serialVersionUID = 1L;
   private List<JugadorDTO> jugadores;

    public PartidaTerminadaDTO() {
    }

    public PartidaTerminadaDTO(TipoMensaje tipoMensaje, String detalleMensaje, List<JugadorDTO> jugadores) {
        super(tipoMensaje, detalleMensaje);
        this.jugadores = jugadores;
    }
    
    public List<JugadorDTO> getJugadores(){
        return jugadores;
    }
    
    public void setJugadores(List<JugadorDTO> jugadores){
        this.jugadores = jugadores;
    }
       
}
