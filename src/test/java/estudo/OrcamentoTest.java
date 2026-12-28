package estudo;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class OrcamentoTest {
    @ParameterizedTest
    @CsvSource({"100,20,120.00", "100,0,100.00", "0.10,0.20,0.30",
                "1.005,0.005,1.02", "100,'',100.00", "100,,100.00"})
    void somaPorParcela(String base, String extra, String esperado) {
        var conta = Orcamento.iniciar(base).definirAdicional(extra);
        assertEquals(new BigDecimal(esperado), conta.total());
    }

    @Test
    void substituirPreservaAdicional() {
        var conta = Orcamento.iniciar("100").definirAdicional("5").substituirBase("20");
        assertEquals(new BigDecimal("25.00"), conta.total());
    }

    @Test
    void corrigirSemAcumular() {
        var primeira = Orcamento.iniciar("100").definirAdicional("20");
        var nova = primeira.definirAdicional("15");
        assertEquals(new BigDecimal("120.00"), primeira.total());
        assertEquals(new BigDecimal("115.00"), nova.total());
        assertEquals(nova, nova.definirAdicional("15"));
    }

    @Test
    void validaEntradas() {
        assertThrows(IllegalArgumentException.class, () -> Orcamento.iniciar("-0.001"));
        assertThrows(IllegalArgumentException.class, () -> Orcamento.iniciar("1").definirAdicional("-2"));
        assertThrows(NumberFormatException.class, () -> Orcamento.iniciar("texto"));
    }

    @Test
    void detalhaSubstituicao() {
        assertEquals("Base 20.00 + adicional 0.00 = 20.00",
                Orcamento.iniciar("100").substituirBase("20").memoria());
    }
}
