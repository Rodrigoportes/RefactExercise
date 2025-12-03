import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;
import br.com.infnet.Exercise1.ClassificadorDeValores;

public class ClassificadorDeValoresTest {

    private ClassificadorDeValores classificador;
    private ByteArrayOutputStream saidaConsole;

    @BeforeEach
    void setup() {
        classificador = new ClassificadorDeValores();
        saidaConsole = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saidaConsole));
    }

    @Test
    void deveImprimirAltoQuandoValorMaiorQueLimite() {
        classificador.imprimirClassificacao(20);

        String saida = saidaConsole.toString();

        assertTrue(saida.contains("ALTO"));
    }

    @Test
    void deveImprimirCasoRaroQuandoValorEhCodigoRaro() {

        classificador.imprimirClassificacao(-9999);

        String saida = saidaConsole.toString();

        assertTrue(saida.contains("CASO RARO"));
    }

    @Test
    void deveImprimirBaixoQuandoValorNaoAtendeOutrasCondicoes() {
        classificador.imprimirClassificacao(3);

        String saida = saidaConsole.toString();

        assertTrue(saida.contains("BAIXO"));
    }
}