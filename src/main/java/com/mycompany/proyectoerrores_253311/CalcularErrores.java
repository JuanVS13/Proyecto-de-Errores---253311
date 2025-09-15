/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectoerrores_253311;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * CalcularErrores.java
 * 
 * Esta clase contiene los metodos para calcular el error absoluto, relativo y relativo en forma de porcentaje
 *
 * @author Juan Antonio Valencia Sánchez
 */
public class CalcularErrores {
    
    /**
     * Calcula el error absoluto restando el valor real y el valor aproximado
     *
     * @param valorReal valor real
     * @param valorAproximado valor aproximado
     * @return error absoluto
     */
    public static BigDecimal calcularErrorAbsoluto(BigDecimal valorReal, BigDecimal valorAproximado) {
        return valorReal.subtract(valorAproximado).abs();
    }

    /**
     * Calcula el error relativo dividiendo el resultado del error absoluto y el valor real
     * 
     * @param valorReal valor real
     * @param valorAproximado valor aproximado
     * @return error relativo en forma fraccional
     * @throws ArithmeticException si el valor real es 0 (no se puede dividir entre 0)
     */
    public static BigDecimal calcularErrorRelativo(BigDecimal valorReal, BigDecimal valorAproximado) {
        if (valorReal.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Error relativo no definido (Valor Real=0)");
        }
        BigDecimal abs = calcularErrorAbsoluto(valorReal, valorAproximado);
        return abs.divide(valorReal.abs(), 20, RoundingMode.HALF_UP);
    }

    /**
     * Calcula el error relativo en porcentaje
     * 
     * @param valorReal valor rea
     * @param valorAproximado valor aproximado
     * @return error relativo en porcentaje
     */
    public static BigDecimal calcularErrorRelativoPorcentaje(BigDecimal valorReal, BigDecimal valorAproximado) {
        BigDecimal rel = calcularErrorRelativo(valorReal, valorAproximado);
        return rel.multiply(BigDecimal.valueOf(100));
    }
}
