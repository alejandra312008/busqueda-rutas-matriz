package com.rutas.matriz;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Clase principal para búsqueda de rutas en matriz usando Stream API y algoritmos DFS/BFS
 * @author Estudiante
 * @version 1.0
 */
public class BuscadorRutas {
    
    private Celda[][] mapa;
    private int filas;
    private int columnas;
    private Celda inicio;
    private Celda destino;
    
    // Direcciones para moverse (arriba, abajo, izquierda, derecha)
    private static final int[][] DIRECCIONES = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    
    /**
     * Constructor
     * @param mapa Matriz de celdas que representa el mapa
     */
    public BuscadorRutas(Celda[][] mapa) {
        this.mapa = mapa;
        this.filas = mapa.length;
        this.columnas = mapa[0].length;
        this.inicio = encontrarCelda(Celda.TipoCelda.INICIO);
        this.destino = encontrarCelda(Celda.TipoCelda.FINAL);
    }
    
    /**
     * Encuentra una celda de un tipo específico usando Stream API
     * @param tipo Tipo de celda a buscar
     * @return Celda encontrada o null si no existe
     */
    private Celda encontrarCelda(Celda.TipoCelda tipo) {
        return Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .filter(celda -> celda.getTipo() == tipo)
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Obtiene todas las celdas transitables usando Stream API
     * @return Lista de celdas transitables
     */
    public List<Celda> obtenerCeldasTransitables() {
        return Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .filter(Celda::esTransitable)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene las celdas adyacentes a una celda dada usando Stream API
     * @param celda Celda de referencia
     * @return Lista de celdas adyacentes transitables
     */
    public List<Celda> obtenerCeldasAdyacentes(Celda celda) {
        return Arrays.stream(DIRECCIONES)
                .map(dir -> new int[]{celda.getFila() + dir[0], celda.getColumna() + dir[1]})
                .filter(coords -> esValida(coords[0], coords[1]))
                .map(coords -> mapa[coords[0]][coords[1]])
                .filter(Celda::esTransitable)
                .collect(Collectors.toList());
    }
    
    /**
     * Verifica si las coordenadas están dentro del mapa
     * @param fila Fila a verificar
     * @param columna Columna a verificar
     * @return true si las coordenadas son válidas
     */
    private boolean esValida(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }
    
    /**
     * Búsqueda en profundidad (DFS) usando Stream API
     * @return Lista de celdas que forman la ruta encontrada
     */
    public List<Celda> buscarRutaDFS() {
        if (inicio == null || destino == null) {
            return Collections.emptyList();
        }
        
        // Limpiar estado anterior
        limpiarVisitas();
        
        Stack<Celda> pila = new Stack<>();
        pila.push(inicio);
        inicio.setVisitada(true);
        
        while (!pila.isEmpty()) {
            Celda actual = pila.pop();
            
            if (actual.equals(destino)) {
                return reconstruirRuta(actual);
            }
            
            // Obtener celdas adyacentes no visitadas usando Stream API
            List<Celda> adyacentes = obtenerCeldasAdyacentes(actual)
                    .stream()
                    .filter(celda -> !celda.isVisitada())
                    .collect(Collectors.toList());
            
            // Procesar celdas adyacentes
            adyacentes.forEach(adyacente -> {
                adyacente.setVisitada(true);
                adyacente.setPadre(actual);
                pila.push(adyacente);
            });
        }
        
        return Collections.emptyList(); // No se encontró ruta
    }
    
    /**
     * Búsqueda en anchura (BFS) usando Stream API
     * @return Lista de celdas que forman la ruta encontrada
     */
    public List<Celda> buscarRutaBFS() {
        if (inicio == null || destino == null) {
            return Collections.emptyList();
        }
        
        // Limpiar estado anterior
        limpiarVisitas();
        
        Queue<Celda> cola = new LinkedList<>();
        cola.offer(inicio);
        inicio.setVisitada(true);
        
        while (!cola.isEmpty()) {
            Celda actual = cola.poll();
            
            if (actual.equals(destino)) {
                return reconstruirRuta(actual);
            }
            
            // Obtener celdas adyacentes no visitadas usando Stream API
            List<Celda> adyacentes = obtenerCeldasAdyacentes(actual)
                    .stream()
                    .filter(celda -> !celda.isVisitada())
                    .collect(Collectors.toList());
            
            // Procesar celdas adyacentes
            adyacentes.forEach(adyacente -> {
                adyacente.setVisitada(true);
                adyacente.setPadre(actual);
                cola.offer(adyacente);
            });
        }
        
        return Collections.emptyList(); // No se encontró ruta
    }
    
    /**
     * Reconstruye la ruta desde el destino hasta el inicio
     * @param destino Celda de destino
     * @return Lista de celdas que forman la ruta
     */
    private List<Celda> reconstruirRuta(Celda destino) {
        List<Celda> ruta = new ArrayList<>();
        Celda actual = destino;
        
        while (actual != null) {
            ruta.add(actual);
            actual = actual.getPadre();
        }
        
        Collections.reverse(ruta);
        return ruta;
    }
    
    /**
     * Limpia el estado de visitas de todas las celdas usando Stream API
     */
    private void limpiarVisitas() {
        Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .forEach(celda -> {
                    celda.setVisitada(false);
                    celda.setPadre(null);
                });
    }
    
    /**
     * Obtiene estadísticas del mapa usando Stream API
     * @return Mapa con estadísticas del mapa
     */
    public Map<String, Long> obtenerEstadisticas() {
        Map<Celda.TipoCelda, Long> conteos = Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .collect(Collectors.groupingBy(
                        Celda::getTipo,
                        Collectors.counting()
                ));
        
        Map<String, Long> estadisticas = new HashMap<>();
        estadisticas.put("Total celdas", (long) (filas * columnas));
        estadisticas.put("Celdas libres", conteos.getOrDefault(Celda.TipoCelda.LIBRE, 0L));
        estadisticas.put("Obstáculos", conteos.getOrDefault(Celda.TipoCelda.OBSTACULO, 0L));
        estadisticas.put("Celdas transitables", (long) obtenerCeldasTransitables().size());
        
        return estadisticas;
    }
    
    /**
     * Obtiene la ruta más corta entre dos puntos
     * @return Lista de celdas de la ruta más corta
     */
    public List<Celda> obtenerRutaMasCorta() {
        List<Celda> rutaBFS = buscarRutaBFS();
        return rutaBFS; // BFS garantiza la ruta más corta
    }
    
    /**
     * Obtiene información detallada de la ruta
     * @param ruta Lista de celdas que forman la ruta
     * @return Mapa con información de la ruta
     */
    public Map<String, Object> obtenerInformacionRuta(List<Celda> ruta) {
        if (ruta.isEmpty()) {
            return Map.of("longitud", 0, "existe", false);
        }
        
        return Map.of(
                "longitud", ruta.size(),
                "existe", true,
                "inicio", ruta.get(0).getCoordenadas(),
                "destino", ruta.get(ruta.size() - 1).getCoordenadas(),
                "celdas", ruta.stream()
                        .map(celda -> celda.getCoordenadas())
                        .collect(Collectors.toList())
        );
    }
    
    // Getters
    public Celda[][] getMapa() { return mapa; }
    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public Celda getInicio() { return inicio; }
    public Celda getDestino() { return destino; }
}