package com.co.banco.utils;

import java.math.BigDecimal;

public final class ConversorMoneda {

    private ConversorMoneda() {
    }

    public static BigDecimal convertir(String texto) {
        String limpio = texto.replaceAll("[^0-9,.\\-]", "");
        int decimal = Math.max(limpio.lastIndexOf(','), limpio.lastIndexOf('.'));

        if (decimal >= 0 && limpio.length() - decimal - 1 <= 2) {
            String entero = limpio.substring(0, decimal).replaceAll("[,.]", "");
            limpio = entero + "." + limpio.substring(decimal + 1);
        } else {
            limpio = limpio.replaceAll("[,.]", "");
        }

        return new BigDecimal(limpio).setScale(2);
    }
}