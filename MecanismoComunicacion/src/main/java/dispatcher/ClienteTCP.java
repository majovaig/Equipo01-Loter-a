/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dispatcher;

import cola.IObserverCola;
import cola.PaqueteRed;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/**
 *
 * @author maria
 */
class ClienteTCP implements IObserverCola {
    
    private void enviar(PaqueteRed paquete){
        try(Socket socketClienteTCP = new Socket(paquete.getIp(), paquete.getPuerto());
            OutputStream out = socketClienteTCP.getOutputStream()) {
            out.write(paquete.getDatos());
            out.flush();
            socketClienteTCP.close();
        } catch(IOException e){
            // no se envío el mensaje
            // aquí tengo duda si deberíamos tener un tiempo límite para esperar en el socket y no dejar al resto en pausa
        }
    }
    
    @Override
    public void update(PaqueteRed paquete){
        enviar(paquete);
    }
    
}
