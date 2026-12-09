/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.IniciarPartida;

import dtos.CartaDTO;
import dtos.CasillaDTO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

/**
 *
 * @author maria
 */
public class PanelCarta extends JPanel {

    private static final int TAMANO = 4;
    private static final int MARGEN = 14;
    private static final int SEPARACION = 6;

    private static final Color FONDO = new Color(196, 160, 110);
    private static final Color RELLENO_CASILLA = new Color(228, 196, 150);
    private static final Color BORDE_CASILLA = new Color(110, 70, 30);
    private static final Color TEXTO = new Color(40, 25, 10);

    private CartaDTO carta;

    public PanelCarta() {
        setBackground(FONDO);
        setOpaque(true);
        setPreferredSize(new Dimension(326, 412));
    }

    public void setCarta(CartaDTO carta) {
        this.carta = carta;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        if (carta == null) {
            return;
        }
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(2f));
        g.drawRect(4, 4, w - 9, h - 9);

        int altoTitulo = 30;
        g.setColor(TEXTO);
        g.setFont(new Font(Font.SERIF, Font.BOLD, 13));
        String titulo = "TABLA " + carta.getNumeroTablero();
        FontMetrics fmTitulo = g.getFontMetrics();
        g.drawString(titulo, (w - fmTitulo.stringWidth(titulo)) / 2, 10 + fmTitulo.getAscent());

        // cuadrícula
        int x0 = MARGEN;
        int y0 = altoTitulo + 8;
        int anchoCelda = (w - 2 * MARGEN - SEPARACION * (TAMANO - 1)) / TAMANO;
        int altoCelda = (h - y0 - MARGEN - SEPARACION * (TAMANO - 1)) / TAMANO;

        for (CasillaDTO c : carta.getCasillas()) {
            int x = x0 + c.getColumna() * (anchoCelda + SEPARACION);
            int y = y0 + c.getFila() * (altoCelda + SEPARACION);
            dibujarCasilla(g, c, x, y, anchoCelda, altoCelda);
        }
        g.dispose();
    }

    private void dibujarCasilla(Graphics2D g, CasillaDTO c, int x, int y, int ancho, int alto) {
        g.setColor(RELLENO_CASILLA);
        g.fillRoundRect(x, y, ancho, alto, 8, 8);
        g.setColor(BORDE_CASILLA);
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect(x, y, ancho, alto, 8, 8);

        g.setColor(TEXTO);
        int pad = 4;

        // número (arriba, chiquito)
        Font fuenteNumero = new Font(Font.SERIF, Font.BOLD, Math.max(9, alto / 8));
        g.setFont(fuenteNumero);
        FontMetrics fmNum = g.getFontMetrics();
        String numero = String.valueOf(c.getNumero());
        g.drawString(numero, x + (ancho - fmNum.stringWidth(numero)) / 2, y + pad + fmNum.getAscent());

        // nombre (centrado en el resto de la casilla, con saltos de línea)
        int yNombre = y + pad + fmNum.getHeight();
        int altoNombre = alto - (yNombre - y) - pad;
        dibujarTextoAjustado(g, c.getNombre().getEtiqueta(), x + pad, yNombre, ancho - 2 * pad, altoNombre);
    }

    /**
     * Parte el texto en renglones y reduce la letra hasta que quepa en el área.
     */
    private void dibujarTextoAjustado(Graphics2D g, String texto, int x, int y, int ancho, int alto) {
        int tamano = Math.max(10, alto / 5);
        List<String> lineas = new ArrayList<>();
        FontMetrics fm = null;
        for (; tamano >= 7; tamano--) {
            g.setFont(new Font(Font.SERIF, Font.PLAIN, tamano));
            fm = g.getFontMetrics();
            lineas = partir(texto, fm, ancho);
            boolean cabeAncho = true;
            for (String linea : lineas) {
                if (fm.stringWidth(linea) > ancho) {
                    cabeAncho = false;
                }
            }
            if (cabeAncho && lineas.size() * fm.getHeight() <= alto) {
                break;
            }
        }
        int altoTotal = lineas.size() * fm.getHeight();
        int yy = y + (alto - altoTotal) / 2 + fm.getAscent();
        for (String linea : lineas) {
            g.drawString(linea, x + (ancho - fm.stringWidth(linea)) / 2, yy);
            yy += fm.getHeight();
        }
    }

    private List<String> partir(String texto, FontMetrics fm, int ancho) {
        List<String> lineas = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        for (String palabra : texto.split(" ")) {
            String prueba = actual.length() == 0 ? palabra : actual + " " + palabra;
            if (fm.stringWidth(prueba) <= ancho || actual.length() == 0) {
                actual = new StringBuilder(prueba);
            } else {
                lineas.add(actual.toString());
                actual = new StringBuilder(palabra);
            }
        }
        if (actual.length() > 0) {
            lineas.add(actual.toString());
        }
        return lineas;
    }

}
