package com.rutas.matriz;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Collectors;

/**
 * Clase para generar mapas de ejemplo y utilidades
 * @author Estudiante
 * @version 1.0
 */
public class GeneradorMapas {
    
    /**
     * Genera un mapa de ejemplo con obstáculos aleatorios
     * @param filas Número de filas
     * @param columnas Número de columnas
     * @param porcentajeObstaculos Porcentaje de obstáculos (0.0 a 1.0)
     * @return Matriz de celdas
     */
    public static Celda[][] generarMapaAleatorio(int filas, int columnas, double porcentajeObstaculos) {
        Random random = new Random();
        Celda[][] mapa = new Celda[filas][columnas];
        
        // Crear todas las celdas como libres
        IntStream.range(0, filas)
                .forEach(fila -> IntStream.range(0, columnas)
                        .forEach(columna -> {
                            Celda.TipoCelda tipo = random.nextDouble() < porcentajeObstaculos 
                                    ? Celda.TipoCelda.OBSTACULO 
                                    : Celda.TipoCelda.LIBRE;
                            mapa[fila][columna] = new Celda(fila, columna, tipo);
                        }));
        
        // Establecer punto de inicio (esquina superior izquierda)
        mapa[0][0].setTipo(Celda.TipoCelda.INICIO);
        
        // Establecer punto de destino (esquina inferior derecha)
        mapa[filas - 1][columnas - 1].setTipo(Celda.TipoCelda.FINAL);
        
        return mapa;
    }
    
    /**
     * Genera un mapa predefinido para pruebas
     * @return Matriz de celdas predefinida
     */
    public static Celda[][] generarMapaPredefinido() {
        Celda[][] mapa = new Celda[5][5];
        
        // Patrón predefinido
        String[] patron = {
            "S....",  // S = Inicio
            ".###.",  // # = Obstáculo
            "..#..",  // . = Libre
            "..#..",  // E = Destino
            "....E"
        };
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                char caracter = patron[i].charAt(j);
                Celda.TipoCelda tipo;
                
                switch (caracter) {
                    case 'S':
                        tipo = Celda.TipoCelda.INICIO;
                        break;
                    case 'E':
                        tipo = Celda.TipoCelda.FINAL;
                        break;
                    case '#':
                        tipo = Celda.TipoCelda.OBSTACULO;
                        break;
                    default:
                        tipo = Celda.TipoCelda.LIBRE;
                }
                
                mapa[i][j] = new Celda(i, j, tipo);
            }
        }
        
        return mapa;
    }
    
    /**
     * Imprime el mapa en consola
     * @param mapa Matriz de celdas
     */
    public static void imprimirMapa(Celda[][] mapa) {
        System.out.println("=== MAPA ===");
        Arrays.stream(mapa)
                .forEach(fila -> {
                    Arrays.stream(fila)
                            .map(celda -> {
                                switch (celda.getTipo()) {
                                    case INICIO: return "S";
                                    case FINAL: return "E";
                                    case OBSTACULO: return "#";
                                    case LIBRE: return ".";
                                    default: return "?";
                                }
                            })
                            .forEach(System.out::print);
                    System.out.println();
                });
        System.out.println();
    }
    
    /**
     * Imprime el mapa con la ruta marcada
     * @param mapa Matriz de celdas
     * @param ruta Lista de celdas que forman la ruta
     */
    public static void imprimirMapaConRuta(Celda[][] mapa, List<Celda> ruta) {
        System.out.println("=== MAPA CON RUTA ===");
        
        // Crear un conjunto de celdas de la ruta para búsqueda rápida
        Set<Celda> celdasRuta = new HashSet<>(ruta);
        
        Arrays.stream(mapa)
                .forEach(fila -> {
                    Arrays.stream(fila)
                            .map(celda -> {
                                if (celdasRuta.contains(celda)) {
                                    return "*"; // Marcar ruta con *
                                }
                                switch (celda.getTipo()) {
                                    case INICIO: return "S";
                                    case FINAL: return "E";
                                    case OBSTACULO: return "#";
                                    case LIBRE: return ".";
                                    default: return "?";
                                }
                            })
                            .forEach(System.out::print);
                    System.out.println();
                });
        System.out.println();
    }
    
    /**
     * Obtiene estadísticas del mapa usando Stream API
     * @param mapa Matriz de celdas
     * @return Mapa con estadísticas
     */
    public static Map<String, Object> obtenerEstadisticasMapa(Celda[][] mapa) {
        Map<Celda.TipoCelda, Long> conteos = Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .collect(Collectors.groupingBy(
                        Celda::getTipo,
                        Collectors.counting()
                ));
        
        Map<String, Object> estadisticas = new HashMap<>();
        estadisticas.put("filas", mapa.length);
        estadisticas.put("columnas", mapa[0].length);
        estadisticas.put("total_celdas", mapa.length * mapa[0].length);
        estadisticas.put("celdas_libres", conteos.getOrDefault(Celda.TipoCelda.LIBRE, 0L));
        estadisticas.put("obstaculos", conteos.getOrDefault(Celda.TipoCelda.OBSTACULO, 0L));
        estadisticas.put("puntos_inicio", conteos.getOrDefault(Celda.TipoCelda.INICIO, 0L));
        estadisticas.put("puntos_destino", conteos.getOrDefault(Celda.TipoCelda.FINAL, 0L));
        
        return estadisticas;
    }
    
    /**
     * Valida que el mapa tenga un inicio y un destino
     * @param mapa Matriz de celdas
     * @return true si el mapa es válido
     */
    public static boolean validarMapa(Celda[][] mapa) {
        long inicioCount = Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .filter(celda -> celda.getTipo() == Celda.TipoCelda.INICIO)
                .count();
        
        long destinoCount = Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .filter(celda -> celda.getTipo() == Celda.TipoCelda.FINAL)
                .count();
        
        return inicioCount == 1 && destinoCount == 1;
    }
    
    /**
     * Obtiene todas las celdas de un tipo específico usando Stream API
     * @param mapa Matriz de celdas
     * @param tipo Tipo de celda a buscar
     * @return Lista de celdas del tipo especificado
     */
    public static List<Celda> obtenerCeldasPorTipo(Celda[][] mapa, Celda.TipoCelda tipo) {
        return Arrays.stream(mapa)
                .flatMap(Arrays::stream)
                .filter(celda -> celda.getTipo() == tipo)
                .collect(Collectors.toList());
    }
}