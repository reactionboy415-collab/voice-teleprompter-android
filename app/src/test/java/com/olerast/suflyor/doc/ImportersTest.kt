package com.olerast.suflyor.doc

import org.junit.Assert.assertEquals
import org.junit.Test
import java.nio.charset.Charset

class ImportersTest {
    private val CP1251 = Charset.forName("windows-1251")
    private val CP1252 = Charset.forName("windows-1252")
    private val KOI8R = Charset.forName("KOI8-R")

    @Test
    fun decodesCommonRussianEncodings() {
        val text = "Привет, мир!"
        assertEquals(text, TextDecoding.decode(text.toByteArray(CP1251)))
        assertEquals(text, TextDecoding.decode(text.toByteArray(KOI8R)))
    }

    @Test
    fun decodesWesternEuropeanEncodings() {
        // German: Für die Straße müssen wir früh los.
        val german = "F\u00fcr die Stra\u00dfe m\u00fcssen wir fr\u00fch los."
        assertEquals("Für die Straße müssen wir früh los.", TextDecoding.decode(german.toByteArray(CP1252)))

        // Spanish: ¿Qué pasó mañana? El niño comió piña.
        val spanish = "\u00bfQu\u00e9 pas\u00f3 ma\u00f1ana? El ni\u00f1o comi\u00f3 pi\u00f1a."
        assertEquals("¿Qué pasó mañana? El niño comió piña.", TextDecoding.decode(spanish.toByteArray(CP1252)))

        // French: Été, Noël, Ça
        val french = "\u00c9t\u00e9, No\u00ebl, \u00c7a"
        assertEquals("Été, Noël, Ça", TextDecoding.decode(french.toByteArray(CP1252)))
    }
}
