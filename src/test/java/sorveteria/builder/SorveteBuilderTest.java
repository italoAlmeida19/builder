package sorveteria.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SorveteBuilderTest {

    @Test
    void deveRetornarExcecaoParaSorveteSemSabor() {
        try {
            SorveteBuilder builder = new SorveteBuilder();
            SorvetePersonalizado sorvete = builder
                    .setTamanho("G")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Sabor base inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarSorveteValidoCompleto() {
        SorveteBuilder builder = new SorveteBuilder();
        SorvetePersonalizado sorvete = builder
                .setSaborBase("Chocolate")
                .setTamanho("G")
                .setCobertura("Caramelo")
                .comGranulado()
                .comPaçoca()
                .comCanudoWafer()
                .emCasquinha()
                .build();

        assertNotNull(sorvete);
        assertEquals("Chocolate", sorvete.getSaborBase());
        assertEquals("G", sorvete.getTamanho());
        assertEquals("Caramelo", sorvete.getCobertura());
        assertTrue(sorvete.isGranulado());
        assertTrue(sorvete.isPaçoca());
        assertTrue(sorvete.isCanudoWafer());
        assertEquals("Casquinha", sorvete.getTipoRecipiente());
    }

    @Test
    void deveRetornarSorveteValidoSimples() {
        SorveteBuilder builder = new SorveteBuilder();
        SorvetePersonalizado sorvete = builder
                .setSaborBase("Baunilha")
                .build();

        assertNotNull(sorvete);
        assertEquals("Baunilha", sorvete.getSaborBase());
        // Verificando valores padrão
        assertEquals("M", sorvete.getTamanho());
        assertEquals("Copo", sorvete.getTipoRecipiente());
        assertFalse(sorvete.isGranulado());
    }
}