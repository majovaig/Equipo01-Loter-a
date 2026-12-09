/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.IniciarPartida;

import dtos.JugadorDTO;
import dtos.PartidaDTO;
import java.util.function.BiConsumer;

/**
 *
 * @author maria
 */
public class ControlInicio {
    
    private IModeloInicio modelo;
    private BiConsumer<JugadorDTO, PartidaDTO> alIniciarPartida;
    
    public ControlInicio(IModeloInicio modelo, BiConsumer<JugadorDTO, PartidaDTO> alIniciarPartida){
        this.modelo = modelo;
        this.alIniciarPartida = alIniciarPartida;
    }
    
    public void mostrarSelector(JugadorDTO j){
        modelo.mostrarVista(j);
    }
    
    public void cambiarVistaPartida(JugadorDTO jugadorConCarta, PartidaDTO p){
        alIniciarPartida.accept(jugadorConCarta, p);
    }
    
    public void seleccionarCarta(Long idCarta){
        modelo.seleccionarCarta(idCarta);
    }
}
