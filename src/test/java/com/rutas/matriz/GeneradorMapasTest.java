package com.rutas.matriz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

/**
 * Pruebas unitarias para la clase GeneradorMapas
 */
public class GeneradorMapasTest {
    
    @Test
    public void testGenerarMapaPredefinido() {
        Celda[][] mapa = GeneradorMapas.generarMapaPredefinido();
        
        assertNotNull(mapa, "El mapa no debe ser null");
        assertEquals(5, mapa.length, "Debe tener 5 filas");
        assertEquals(5, mapa[0].length, "Debe tener 5 columnas");
        
        // Verificar que tenga inicio y destino
        assertTrue(GeneradorMapas.validarMapa(mapa), "El mapa debe ser válido");
    }
    
    @Test
    public void testGenerarMapaAleatorio() {
        Celda[][] mapa = GeneradorMapas.generarMapaAleatorio(4, 4, 0.2);
        
        assertNotNull(mapa, "El mapa no debe ser null");
        assertEquals(4, mapa.length, "Debe tener 4 filas");
        assertEquals(4, mapa[0].length, "Debe tener 4 columnas");
        
        // Verificar que tenga inicio y destino
        assertTrue(GeneradorMapas.validarMapa(mapa), "El mapa debe ser válido");
    }
    
    @Test
    public void testValidarMapa() {
        Celda[][] mapaValido = GeneradorMapas.generarMapaPredefinido();
        assertTrue(GeneradorMapas.validarMapa(mapaValido), "El mapa predefinido debe ser válido");
        
        // Crear mapa inválido (sin inicio)
        Celda[][] mapaInvalido = new Celda[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                mapaInvalido[i][j] = new Celda(i, j, Celda.TipoCelda.LIBRE);
            }
        }
        mapaInvalido[1][1].setTipo(Celda.TipoCelda.FINAL);
        
        assertFalse(GeneradorMapas.validarMapa(mapaInvalido), "El mapa sin inicio debe ser inválido");
    }
    
    @Test
    public void testObtenerEstadisticasMapa() {
        Celda[][] mapa = GeneradorMapas.generarMapaPredefinido();
        Map<String, Object> estadisticas = GeneradorMapas.obtenerEstadisticasMapa(mapa);
        
        assertNotNull(estadisticas, "Las estadísticas no deben ser null");
        assertTrue(estadisticas.containsKey("filas"), "Debe contener filas");
        assertTrue(estadisticas.containsKey("columnas"), "Debe contener columnas");
        assertTrue(estadisticas.containsKey("total_celdas"), "Debe contener total de celdas");
        
        assertEquals(5, estadisticas.get("filas"), "Debe tener 5 filas");
        assertEquals(5, estadisticas.get("columnas"), "Debe tener 5 columnas");
        assertEquals(25, estadisticas.get("total_celdas"), "Debe tener 25 celdas en total");
    }
    
    @Test
    public void testObtenerCeldasPorTipo() {
        Celda[][] mapa = GeneradorMapas.generarMapaPredefinido();
        
        List<Celda> celdasLibres = GeneradorMapas.obtenerCeldasPorTipo(mapa, Celda.TipoCelda.LIBRE);
        List<Celda> obstaculos = GeneradorMapas.obtenerCeldasPorTipo(mapa, Celda.TipoCelda.OBSTACULO);
        List<Celda> inicio = GeneradorMapas.obtenerCeldasPorTipo(mapa, Celda.TipoCelda.INICIO);
        List<Celda> destino = GeneradorMapas.obtenerCeldasPorTipo(mapa, Celda.TipoCelda.FINAL);
        
        assertNotNull(celdasLibres, "Las celdas libres no deben ser null");
        assertNotNull(obstaculos, "Los obstáculos no deben ser null");
        assertNotNull(inicio, "El inicio no debe ser null");
        assertNotNull(destino, "El destino no debe ser null");
        
        assertEquals(1, inicio.size(), "Debe haber exactamente 1 celda de inicio");
        assertEquals(1, destino.size(), "Debe haber exactamente 1 celda de destino");
        
        // Verificar que todas las celdas tengan el tipo correcto
        for (Celda celda : celdasLibres) {
            assertEquals(Celda.TipoCelda.LIBRE, celda.getTipo(), "Debe ser celda libre");
        }
        
        for (Celda celda : obstaculos) {
            assertEquals(Celda.TipoCelda.OBSTACULO, celda.getTipo(), "Debe ser obstáculo");
        }
    }
}