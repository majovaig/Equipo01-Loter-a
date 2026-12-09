package dtos;

import com.mycompany.loteria_comun.enums.TipoMensaje;

/**
 * Notificación de arranque de la partida.
 */
public class PartidaArrancadaDTO extends MensajeDTO {

    private static final long serialVersionUID = 1L;
    private PartidaDTO partida;
    
    public PartidaArrancadaDTO() {
    }

    public PartidaArrancadaDTO(TipoMensaje tipoMensaje, String detalleMensaje, PartidaDTO p) {
        super(tipoMensaje, detalleMensaje);
        partida = p;
    }
    
    public PartidaDTO getPartida() {
        return partida;
    }

    public void setPartida(PartidaDTO p) {
        this.partida = p;
    }
}
