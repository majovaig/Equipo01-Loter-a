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
public class CatalogoDevueltoDTO extends MensajeDTO {
    
    private static final long serialVersionUID = 1L;
    private CatalogoCartasDTO catalogo;
    
    public CatalogoDevueltoDTO(){}
    
    public CatalogoDevueltoDTO(TipoMensaje t, String detalleMensaje, CatalogoCartasDTO c){
        super(t, detalleMensaje);
        this.catalogo = c;
    }
    
    public CatalogoCartasDTO getCatalogo(){
        return catalogo;
    }
    
    public void setCatalogo(CatalogoCartasDTO c){
        this.catalogo = c;
    }
}
