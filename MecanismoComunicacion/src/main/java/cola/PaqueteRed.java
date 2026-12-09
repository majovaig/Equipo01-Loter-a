/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cola;

/**
 *
 * @author maria
 */
public class PaqueteRed {
    
    private final byte[] datos;
    private final String ip;
    private final int puerto;
    
    public PaqueteRed(byte[] datos, String ip, int puerto){
        this.datos = datos;
        this.ip = ip;
        this.puerto = puerto;
    }
    
    public byte[] getDatos() { return datos; }
    
    public String getIp() { return ip; }
    
    public int getPuerto() { return puerto; }
}
