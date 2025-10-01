package com.rutas.matriz;

/**
 * Clase que representa una celda en el mapa
 * @author Estudiante
 * @version 1.0
 */
public class Celda {
    private int fila;
    private int columna;
    private TipoCelda tipo;
    private boolean visitada;
    private Celda padre; // Para reconstruir la ruta
    
    public enum TipoCelda {
        LIBRE,      // Celda libre por la que se puede pasar
        OBSTACULO,  // Celda con obstáculo
        INICIO,     // Punto de inicio
        FINAL       // Punto de destino
    }
    
    public Celda(int fila, int columna, TipoCelda tipo) {
        this.fila = fila;
        this.columna = columna;
        this.tipo = tipo;
        this.visitada = false;
        this.padre = null;
    }
    
    // Getters y Setters
    public int getFila() { return fila; }
    public void setFila(int fila) { this.fila = fila; }
    
    public int getColumna() { return columna; }
    public void setColumna(int columna) { this.columna = columna; }
    
    public TipoCelda getTipo() { return tipo; }
    public void setTipo(TipoCelda tipo) { this.tipo = tipo; }
    
    public boolean isVisitada() { return visitada; }
    public void setVisitada(boolean visitada) { this.visitada = visitada; }
    
    public Celda getPadre() { return padre; }
    public void setPadre(Celda padre) { this.padre = padre; }
    
    /**
     * Verifica si la celda es transitable
     * @return true si se puede pasar por esta celda
     */
    public boolean esTransitable() {
        return tipo == TipoCelda.LIBRE || tipo == TipoCelda.INICIO || tipo == TipoCelda.FINAL;
    }
    
    /**
     * Obtiene las coordenadas como un par
     * @return Par de coordenadas (fila, columna)
     */
    public java.util.AbstractMap.SimpleEntry<Integer, Integer> getCoordenadas() {
        return new java.util.AbstractMap.SimpleEntry<>(fila, columna);
    }
    
    @Override
    public String toString() {
        return String.format("Celda(%d,%d,%s)", fila, columna, tipo);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Celda celda = (Celda) obj;
        return fila == celda.fila && columna == celda.columna;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(fila, columna);
    }
}