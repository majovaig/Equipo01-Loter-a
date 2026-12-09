/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mvc.IniciarPartida;

import com.mycompany.loteria_comun.enums.TipoMensaje;
import dtos.CartaDTO;
import dtos.JugadorDTO;
import dtos.PartidaDTO;
import java.util.List;

/**
 *
 * @author maria
 */
public interface IModeloInicio {
    
    public void suscribir(IObserverInicio s);
    
    public List<CartaDTO> getCatalogoCartas();
    
    public void mostrarVista(JugadorDTO j);
    
    public TipoMensaje getTipoMensaje();
    
    public String getDetalleMensaje();
    
    public void seleccionarCarta(Long idCarta);
    
    public Long getCartaSeleccionada();
    
    public JugadorDTO getJugador();
    
    public PartidaDTO getPartida();
}
