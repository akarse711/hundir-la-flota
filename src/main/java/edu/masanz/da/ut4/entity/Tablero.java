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
        int barcoFila = barco.getFila();
        int barcoColumna = barco.getColumna();
        int barcoLongitud = barco.getLongitud();
        if (barco.isVertical()){
            return barcoFila >= 0 && barcoColumna >= 0 &&
                    altura > barcoFila + barcoLongitud && anchura > barcoColumna;
        } else {
            return barcoFila >= 0 && barcoColumna >= 0 &&
                    anchura > barcoColumna + barcoLongitud && altura > barcoFila;
        }
    }
    public boolean hayColision(Barco barco1, Barco barco2) {
        int barcoUnoFila = barco1.getFila();
        int barcoUnoColumna = barco1.getColumna();
        int barcoUnoLong = barco1.getLongitud();

        int barcoDosFila = barco2.getFila();
        int barcoDosColumna = barco2.getColumna();
        int barcoDosLong = barco2.getLongitud();

        if (barco1.isVertical() && barco2.isVertical()) {
            return barcoUnoColumna == barcoDosColumna &&
                    barcoUnoFila <= barcoDosFila + barcoDosLong - 1 &&
                    barcoDosFila <= barcoUnoFila + barcoUnoLong - 1;
        }

        if (!barco1.isVertical() && !barco2.isVertical()) {
            return barcoUnoFila == barcoDosFila &&
                    barcoUnoColumna <= barcoDosColumna + barcoDosLong - 1 &&
                    barcoDosColumna <= barcoUnoColumna + barcoUnoLong - 1;
        }

        if (barco1.isVertical() && !barco2.isVertical()) {
            return barcoDosColumna >= barcoUnoColumna &&
                    barcoDosColumna <= barcoUnoColumna &&
                    barcoUnoFila >= barcoDosFila &&
                    barcoUnoFila <= barcoDosFila + barcoDosLong - 1;
        }

        return barcoUnoColumna >= barcoDosColumna &&
                barcoUnoColumna <= barcoDosColumna + barcoDosLong - 1 &&
                barcoDosFila >= barcoUnoFila &&
                barcoDosFila <= barcoUnoFila;
    }
}
