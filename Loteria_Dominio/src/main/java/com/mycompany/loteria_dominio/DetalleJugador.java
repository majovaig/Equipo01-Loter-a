package com.mycompany.loteria_dominio;

/**
 * Lo que cambia durante la partida para un jugador: su carta y su puntaje.
 *
 * @author nafbr
 */
class DetalleJugador {

    private int puntaje;
    private Carta carta;

    public DetalleJugador() {
    }

    public boolean marcarCasilla(long id, Tarjeta t) {
        return carta.marcarCasilla(id, t);
    }

    public void sumarPuntaje(int puntos) {
        puntaje += puntos;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public Carta getCarta() {
        return carta;
    }
    
    public void setCarta(Carta c){
        c.setOcupada();
        carta = c;
    }
    
}
