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
public class TarjetaTiradaDTO extends MensajeDTO {
    
    private TarjetaDTO tarjeta;
    
    public TarjetaTiradaDTO() {
    }

    public TarjetaTiradaDTO(TarjetaDTO tarjeta) {
        this.tarjeta = tarjeta;
    }

    public TarjetaTiradaDTO(TipoMensaje tipoMensaje, String detalleMensaje, TarjetaDTO t) {
        super(tipoMensaje, detalleMensaje);
        this.tarjeta = t;
    }

    public TarjetaDTO getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(TarjetaDTO t) {
        this.tarjeta = t;
    }
    
}
