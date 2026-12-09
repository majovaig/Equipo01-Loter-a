/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import java.util.List;

/**
 *
 * @author maria
 */
public class CatalogoCartasDTO {
    
    private List<CartaDTO> cartas;
    
    public CatalogoCartasDTO(){}
    
    public List<CartaDTO> getCartas(){
        return cartas;
    }
    
    public void setCartas(List<CartaDTO> c){
        this.cartas = c;
    }
}
