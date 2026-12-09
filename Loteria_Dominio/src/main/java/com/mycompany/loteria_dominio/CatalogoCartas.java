/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loteria_dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author maria
 */
class CatalogoCartas {
    
    private List<Carta> cartas;
    
    public CatalogoCartas(){
        cartas = new ArrayList<>();
    }
    
    public CatalogoCartas(List<Tarjeta> todasLasTarjetas){
        this();
        cargarCartas(todasLasTarjetas);
    }
    
    private void cargarCartas(List<Tarjeta> todasLasTarjetas){
        Map<Integer, Tarjeta> porNumero = new HashMap<>();
        for(Tarjeta t : todasLasTarjetas){
            porNumero.put(t.getNumero(), t);
        }
        List<Carta> nuevas = new ArrayList<>();
        int[][] disenos = DisenioTableros.DISENOS;
        for(int i = 0; i < disenos.length; i++){
            List<Tarjeta> tarjetas = new ArrayList<>();
            for(int numero : disenos[i]){
                Tarjeta t = porNumero.get(numero);
                if(t == null){
                    throw new IllegalArgumentException("Falta la tarjeta número " + numero);
                }
                tarjetas.add(t);
            }
            nuevas.add(new Carta(i+1, tarjetas));
        }
        cartas = nuevas;
    }
    
    public List<Carta> getCartas(){
        return cartas;
    }
    
    public void setCartas(List<Carta> cartas){
        this.cartas = cartas;
    }
    
    public Carta getCarta(Long id){
        Carta carta = null;
        for(Carta c : cartas){
            if(c.getId().equals(id)){
                carta = c;
            }
        }
        if(carta != null){
            if(carta.isDisponible()){
                return carta;
            } else {
                carta = null;
            }
        }
        return carta;
    }
}
