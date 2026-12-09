package com.mycompany.loteria_comun.enums;

/**
 * Tipos de mensaje del protocolo cliente-servidor.
 *
 * @author nafbr
 */
public enum TipoMensaje {
    // cliente-servidor
    REGISTRAR_JUGADOR, MARCAR_CASILLA, RECLAMAR_ACCION, SOLICITAR_CATALOGO, SELECCIONAR_CARTA,
    // servidor -cliente
    JUGADOR_REGISTRADO, ESTADO, CATALOGO_DEVUELTO, CARTA_ASIGNADA, ERROR, PARTIDA_ARRANCADA, TARJETA_TIRADA, ACCION_RECLAMADA, CASILLA_MARCADA, PARTIDA_TERMINADA
}
