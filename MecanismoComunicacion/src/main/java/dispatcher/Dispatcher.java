/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispatcher;

import cola.ColaMensajes;
import cola.PaqueteRed;

/**
 *
 * @author maria
 */
class Dispatcher implements IDispatcher {

    private ColaMensajes cola;
    
    public Dispatcher(ColaMensajes cola){
        this.cola = cola;
    }
    
    // en el diagrama están el ip y el puerto pero el cliente ya tiene esa info 
    // así q como q está demás
    @Override
    public void enviar(byte[] info, String ip, int puerto){
        cola.agregar(new PaqueteRed(info, ip, puerto));
    }
}
