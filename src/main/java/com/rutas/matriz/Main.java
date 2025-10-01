package com.rutas.matriz;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase principal que demuestra el uso de Stream API para búsqueda de rutas en matriz
 * @author Estudiante
 * @version 1.0
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== BÚSQUEDA DE RUTAS EN MATRIZ CON STREAM API ===");
        System.out.println("==================================================\n");
        
        // Generar mapa de ejemplo
        System.out.println("1. GENERANDO MAPA DE EJEMPLO...");
        Celda[][] mapa = GeneradorMapas.generarMapaPredefinido();
        GeneradorMapas.imprimirMapa(mapa);
        
        // Crear buscador de rutas
        BuscadorRutas buscador = new BuscadorRutas(mapa);
        
        // Demostrar operaciones con Stream API
        demostrarStreamAPI(buscador);
        
        // Buscar rutas con diferentes algoritmos
        buscarRutas(buscador);
        
        // Análisis avanzado con Stream API
        analisisAvanzado(buscador);
        
        // Demostrar con mapa aleatorio
        demostrarMapaAleatorio();
    }
    
    /**
     * Demuestra el uso de Stream API para manipulación de datos
     */
    private static void demostrarStreamAPI(BuscadorRutas buscador) {
        System.out.println("2. DEMOSTRACIÓN DE STREAM API...");
        System.out.println("================================\n");
        
        // Obtener estadísticas del mapa
        Map<String, Long> estadisticas = buscador.obtenerEstadisticas();
        System.out.println("Estadísticas del mapa:");
        estadisticas.forEach((clave, valor) -> 
            System.out.println("  " + clave + ": " + valor));
        System.out.println();
        
        // Obtener celdas transitables
        List<Celda> celdasTransitables = buscador.obtenerCeldasTransitables();
        System.out.println("Celdas transitables encontradas: " + celdasTransitables.size());
        
        // Agrupar celdas por tipo usando Stream API
        Map<Celda.TipoCelda, List<Celda>> celdasPorTipo = celdasTransitables.stream()
                .collect(Collectors.groupingBy(Celda::getTipo));
        
        System.out.println("Distribución por tipo:");
        celdasPorTipo.forEach((tipo, celdas) -> 
            System.out.println("  " + tipo + ": " + celdas.size() + " celdas"));
        System.out.println();
        
        // Obtener coordenadas de celdas libres
        List<Map.Entry<Integer, Integer>> coordenadasLibres = celdasTransitables.stream()
                .filter(celda -> celda.getTipo() == Celda.TipoCelda.LIBRE)
                .map(Celda::getCoordenadas)
                .collect(Collectors.toList());
        
        System.out.println("Coordenadas de celdas libres:");
        coordenadasLibres.forEach(coord -> 
            System.out.println("  (" + coord.getKey() + "," + coord.getValue() + ")"));
        System.out.println();
    }
    
    /**
     * Busca rutas usando diferentes algoritmos
     */
    private static void buscarRutas(BuscadorRutas buscador) {
        System.out.println("3. BÚSQUEDA DE RUTAS...");
        System.out.println("======================\n");
        
        // Búsqueda DFS
        System.out.println("Búsqueda en Profundidad (DFS):");
        List<Celda> rutaDFS = buscador.buscarRutaDFS();
        if (!rutaDFS.isEmpty()) {
            System.out.println("Ruta encontrada con " + rutaDFS.size() + " pasos");
            GeneradorMapas.imprimirMapaConRuta(buscador.getMapa(), rutaDFS);
        } else {
            System.out.println("No se encontró ruta con DFS");
        }
        
        // Búsqueda BFS
        System.out.println("Búsqueda en Anchura (BFS):");
        List<Celda> rutaBFS = buscador.buscarRutaBFS();
        if (!rutaBFS.isEmpty()) {
            System.out.println("Ruta encontrada con " + rutaBFS.size() + " pasos");
            GeneradorMapas.imprimirMapaConRuta(buscador.getMapa(), rutaBFS);
        } else {
            System.out.println("No se encontró ruta con BFS");
        }
        
        // Comparar rutas
        if (!rutaDFS.isEmpty() && !rutaBFS.isEmpty()) {
            System.out.println("Comparación de algoritmos:");
            System.out.println("  DFS: " + rutaDFS.size() + " pasos");
            System.out.println("  BFS: " + rutaBFS.size() + " pasos");
            System.out.println("  BFS garantiza la ruta más corta: " + 
                (rutaBFS.size() <= rutaDFS.size() ? "Sí" : "No"));
        }
        System.out.println();
    }
    
    /**
     * Realiza análisis avanzado usando Stream API
     */
    private static void analisisAvanzado(BuscadorRutas buscador) {
        System.out.println("4. ANÁLISIS AVANZADO CON STREAM API...");
        System.out.println("=====================================\n");
        
        // Obtener información de la ruta más corta
        List<Celda> rutaMasCorta = buscador.obtenerRutaMasCorta();
        if (!rutaMasCorta.isEmpty()) {
            Map<String, Object> infoRuta = buscador.obtenerInformacionRuta(rutaMasCorta);
            System.out.println("Información de la ruta más corta:");
            infoRuta.forEach((clave, valor) -> 
                System.out.println("  " + clave + ": " + valor));
            System.out.println();
        }
        
        // Demostrar operaciones avanzadas con Stream API
        System.out.println("Operaciones avanzadas con Stream API:");
        
        // Obtener celdas adyacentes al inicio
        List<Celda> adyacentesInicio = buscador.obtenerCeldasAdyacentes(buscador.getInicio());
        System.out.println("Celdas adyacentes al inicio: " + adyacentesInicio.size());
        
        // Obtener celdas transitables ordenadas por distancia al destino
        List<Celda> celdasOrdenadas = buscador.obtenerCeldasTransitables().stream()
                .sorted((c1, c2) -> {
                    int dist1 = Math.abs(c1.getFila() - buscador.getDestino().getFila()) +
                               Math.abs(c1.getColumna() - buscador.getDestino().getColumna());
                    int dist2 = Math.abs(c2.getFila() - buscador.getDestino().getFila()) +
                               Math.abs(c2.getColumna() - buscador.getDestino().getColumna());
                    return Integer.compare(dist1, dist2);
                })
                .collect(Collectors.toList());
        
        System.out.println("Celdas transitables ordenadas por distancia al destino:");
        celdasOrdenadas.stream()
                .limit(5) // Mostrar solo las 5 más cercanas
                .forEach(celda -> {
                    int distancia = Math.abs(celda.getFila() - buscador.getDestino().getFila()) +
                                   Math.abs(celda.getColumna() - buscador.getDestino().getColumna());
                    System.out.println("  " + celda.getCoordenadas() + " (distancia: " + distancia + ")");
                });
        
        System.out.println();
    }
    
    /**
     * Demuestra el funcionamiento con un mapa aleatorio
     */
    private static void demostrarMapaAleatorio() {
        System.out.println("5. DEMOSTRACIÓN CON MAPA ALEATORIO...");
        System.out.println("====================================\n");
        
        // Generar mapa aleatorio
        Celda[][] mapaAleatorio = GeneradorMapas.generarMapaAleatorio(6, 6, 0.3);
        System.out.println("Mapa aleatorio generado:");
        GeneradorMapas.imprimirMapa(mapaAleatorio);
        
        // Crear buscador
        BuscadorRutas buscadorAleatorio = new BuscadorRutas(mapaAleatorio);
        
        // Obtener estadísticas
        Map<String, Object> estadisticas = GeneradorMapas.obtenerEstadisticasMapa(mapaAleatorio);
        System.out.println("Estadísticas del mapa aleatorio:");
        estadisticas.forEach((clave, valor) -> 
            System.out.println("  " + clave + ": " + valor));
        System.out.println();
        
        // Buscar ruta
        List<Celda> ruta = buscadorAleatorio.buscarRutaBFS();
        if (!ruta.isEmpty()) {
            System.out.println("Ruta encontrada con " + ruta.size() + " pasos:");
            GeneradorMapas.imprimirMapaConRuta(mapaAleatorio, ruta);
        } else {
            System.out.println("No se encontró ruta en el mapa aleatorio");
        }
        
        System.out.println("\n=== DEMOSTRACIÓN COMPLETADA ===");
    }
}