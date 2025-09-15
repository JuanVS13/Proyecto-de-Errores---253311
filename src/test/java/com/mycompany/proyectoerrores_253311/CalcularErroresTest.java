/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.proyectoerrores_253311;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CalcularErroresTest.java
 * 
 * Clase de prueba para los metodos de la clase CalcularErrores
 *
 * @author Juan Antonio Valencia Sánchez
 */
public class CalcularErroresTest {
    
    public CalcularErroresTest() {
    }

    @Test
    public void testCalcularErrorAbsoluto() {
        BigDecimal v = new BigDecimal("25.0");
        BigDecimal a = new BigDecimal("24.7");
        BigDecimal esperado = new BigDecimal("0.3");
        assertEquals(esperado, CalcularErrores.calcularErrorAbsoluto(v, a));
    }

    @Test
    public void testCalcularErrorRelativo() {
        BigDecimal v = new BigDecimal("25.0");
        BigDecimal a = new BigDecimal("24.7");
        BigDecimal esperado = new BigDecimal("0.012");
        BigDecimal resultado = CalcularErrores.calcularErrorRelativo(v, a)
                .setScale(3, RoundingMode.HALF_UP);
        assertEquals(esperado, resultado);
    }

    @Test
    public void testCalcularErrorRelativoPorcentaje() {
        BigDecimal v = new BigDecimal("25.0");
        BigDecimal a = new BigDecimal("24.7");
        BigDecimal esperado = new BigDecimal("1.2");
        BigDecimal resultado = CalcularErrores.calcularErrorRelativoPorcentaje(v, a)
                .setScale(1, RoundingMode.HALF_UP);
        assertEquals(esperado, resultado);
    }
}
