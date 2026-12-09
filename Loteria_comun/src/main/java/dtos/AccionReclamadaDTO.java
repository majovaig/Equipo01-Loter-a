/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import com.mycompany.loteria_comun.enums.NombreAccion;
import com.mycompany.loteria_comun.enums.TipoMensaje;
import java.util.List;

/**
 *
 * @author maria
 */
public class AccionReclamadaDTO extends MensajeDTO {
    
    private JugadorDTO jugador;
    private NombreAccion accion;
    private int puntaje;
    private List<AccionDTO> acciones;
    
    public AccionReclamadaDTO() {
    }

    public AccionReclamadaDTO(NombreAccion a, JugadorDTO j) {
        this.accion = a;
        this.jugador = j;
    }

    public AccionReclamadaDTO(TipoMensaje tipoMensaje, String detalleMensaje, NombreAccion a, JugadorDTO j, List<AccionDTO> acciones) {
        super(tipoMensaje, detalleMensaje);
        this.accion = a;
        this.jugador = j;
        this.acciones = acciones;
    }

    public NombreAccion getAccion() {
        return accion;
    }

    public void setAccion(NombreAccion a) {
        this.accion = a;
    }

    public JugadorDTO getJugador() {
        return jugador;
    }

    public void setJugador(JugadorDTO j) {
        this.jugador = j;
    }
    
    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int p) {
        this.puntaje = p;
    }

    public List<AccionDTO> getAcciones() {
        return acciones;
    }

    public void setAcciones(List<AccionDTO> acciones) {
        this.acciones = acciones;
    }
    
}
