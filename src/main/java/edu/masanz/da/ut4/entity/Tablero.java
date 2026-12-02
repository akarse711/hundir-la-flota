package edu.masanz.da.ut4.entity;

public class Tablero {
    private int anchura;
    private int altura;
    private String nombreJugador;
    private Barco barco1, barco2, barco3;


    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar(Barco barco) {
        if (barco.getFila() < 0 || barco.getColumna() < 0) {
            return false;
        }
        if (barco.getFila() >= altura || barco.getColumna() >= anchura) {
            return false;
        }
        if (barco.isVertical()) {
            if(barco.getFila() + barco.getLongitud() > altura) {
                return false;
            }
        }
        return false;
    }
}
