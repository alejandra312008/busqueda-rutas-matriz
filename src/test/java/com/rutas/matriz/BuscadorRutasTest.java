package com.rutas.matriz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

/**
 * Pruebas unitarias para la clase BuscadorRutas
 */
public class BuscadorRutasTest {
    
    private BuscadorRutas buscador;
    private Celda[][] mapa;
    
    @BeforeEach
    public void setUp() {
        // Crear mapa de prueba
        mapa = new Celda[3][3];
        
        // Llenar el mapa
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mapa[i][j] = new Celda(i, j, Celda.TipoCelda.LIBRE);
            }
        }
        
        // Establecer inicio y destino
        mapa[0][0].setTipo(Celda.TipoCelda.INICIO);
        mapa[2][2].setTipo(Celda.TipoCelda.FINAL);
        
        // Agregar un obstáculo
        mapa[1][1].setTipo(Celda.TipoCelda.OBSTACULO);
        
        buscador = new BuscadorRutas(mapa);
    }
    
    @Test
    public void testBuscarRutaDFS() {
        List<Celda> ruta = buscador.buscarRutaDFS();
        assertFalse(ruta.isEmpty(), "Debe encontrar una ruta");
        assertEquals(mapa[0][0], ruta.get(0), "La ruta debe empezar en el inicio");
        assertEquals(mapa[2][2], ruta.get(ruta.size() - 1), "La ruta debe terminar en el destino");
    }
    
    @Test
    public void testBuscarRutaBFS() {
        List<Celda> ruta = buscador.buscarRutaBFS();
        assertFalse(ruta.isEmpty(), "Debe encontrar una ruta");
        assertEquals(mapa[0][0], ruta.get(0), "La ruta debe empezar en el inicio");
        assertEquals(mapa[2][2], ruta.get(ruta.size() - 1), "La ruta debe terminar en el destino");
    }
    
    @Test
    public void testObtenerCeldasTransitables() {
        List<Celda> celdasTransitables = buscador.obtenerCeldasTransitables();
        assertFalse(celdasTransitables.isEmpty(), "Debe haber celdas transitables");
        
        // Verificar que todas las celdas sean transitables
        for (Celda celda : celdasTransitables) {
            assertTrue(celda.esTransitable(), "Todas las celdas deben ser transitables");
        }
    }
    
    @Test
    public void testObtenerCeldasAdyacentes() {
        Celda celdaInicio = mapa[0][0];
        List<Celda> adyacentes = buscador.obtenerCeldasAdyacentes(celdaInicio);
        
        // Debe tener al menos una celda adyacente
        assertFalse(adyacentes.isEmpty(), "Debe tener celdas adyacentes");
        
        // Verificar que todas las adyacentes sean transitables
        for (Celda adyacente : adyacentes) {
            assertTrue(adyacente.esTransitable(), "Las celdas adyacentes deben ser transitables");
        }
    }
    
    @Test
    public void testObtenerEstadisticas() {
        Map<String, Long> estadisticas = buscador.obtenerEstadisticas();
        
        assertNotNull(estadisticas, "Las estadísticas no deben ser null");
        assertTrue(estadisticas.containsKey("Total celdas"), "Debe contener total de celdas");
        assertTrue(estadisticas.containsKey("Celdas libres"), "Debe contener celdas libres");
        assertTrue(estadisticas.containsKey("Obstáculos"), "Debe contener obstáculos");
        
        assertEquals(9L, estadisticas.get("Total celdas"), "Debe tener 9 celdas en total");
        assertEquals(1L, estadisticas.get("Obstáculos"), "Debe tener 1 obstáculo");
    }
    
    @Test
    public void testObtenerRutaMasCorta() {
        List<Celda> rutaCorta = buscador.obtenerRutaMasCorta();
        assertFalse(rutaCorta.isEmpty(), "Debe encontrar una ruta");
        
        // BFS garantiza la ruta más corta
        List<Celda> rutaBFS = buscador.buscarRutaBFS();
        assertEquals(rutaBFS.size(), rutaCorta.size(), "La ruta más corta debe ser igual a BFS");
    }
    
    @Test
    public void testObtenerInformacionRuta() {
        List<Celda> ruta = buscador.buscarRutaBFS();
        Map<String, Object> info = buscador.obtenerInformacionRuta(ruta);
        
        assertNotNull(info, "La información no debe ser null");
        assertTrue((Boolean) info.get("existe"), "Debe indicar que la ruta existe");
        assertTrue((Integer) info.get("longitud") > 0, "La longitud debe ser mayor a 0");
    }
    
    @Test
    public void testMapaSinRuta() {
        // Crear un mapa sin ruta posible
        Celda[][] mapaSinRuta = new Celda[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mapaSinRuta[i][j] = new Celda(i, j, Celda.TipoCelda.OBSTACULO);
            }
        }
        mapaSinRuta[0][0].setTipo(Celda.TipoCelda.INICIO);
        mapaSinRuta[2][2].setTipo(Celda.TipoCelda.FINAL);
        
        BuscadorRutas buscadorSinRuta = new BuscadorRutas(mapaSinRuta);
        List<Celda> ruta = buscadorSinRuta.buscarRutaBFS();
        
        assertTrue(ruta.isEmpty(), "No debe encontrar ruta en un mapa sin solución");
    }
}