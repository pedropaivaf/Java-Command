package casa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControleRemotoTest {

    ControleRemoto controle;
    Lampada lampada;
    ArCondicionado ar;

    @BeforeEach
    public void setUp() {
        controle = new ControleRemoto();
        lampada  = new Lampada("Sala");
        ar       = new ArCondicionado("Quarto");
    }

    @Test
    public void deveLigarLampada() {
        System.out.println("[COMMAND] executar(LigarLampada) | lampada desligada");
        controle.executar(new LigarLampada(lampada));
        System.out.println("  -> lampada ligada: " + lampada.isLigada() + " (esperado: true)");
        assertTrue(lampada.isLigada());
    }

    @Test
    public void deveDesligarLampada() {
        lampada.ligar();
        System.out.println("[COMMAND] executar(DesligarLampada) | lampada ligada");
        controle.executar(new DesligarLampada(lampada));
        System.out.println("  -> lampada ligada: " + lampada.isLigada() + " (esperado: false)");
        assertFalse(lampada.isLigada());
    }

    @Test
    public void deveDesfazerLigarLampada() {
        controle.executar(new LigarLampada(lampada));
        System.out.println("[COMMAND] desfazer LigarLampada | lampada estava ligada");
        controle.desfazer();
        System.out.println("  -> lampada ligada apos desfazer: " + lampada.isLigada() + " (esperado: false)");
        assertFalse(lampada.isLigada());
    }

    @Test
    public void deveDesfazerDesligarLampada() {
        lampada.ligar();
        controle.executar(new DesligarLampada(lampada));
        System.out.println("[COMMAND] desfazer DesligarLampada | lampada estava desligada");
        controle.desfazer();
        System.out.println("  -> lampada ligada apos desfazer: " + lampada.isLigada() + " (esperado: true)");
        assertTrue(lampada.isLigada());
    }

    @Test
    public void deveLigarArCondicionado() {
        System.out.println("[COMMAND] executar(LigarArCondicionado)");
        controle.executar(new LigarArCondicionado(ar));
        System.out.println("  -> ar ligado: " + ar.isLigado() + " (esperado: true)");
        assertTrue(ar.isLigado());
    }

    @Test
    public void deveDesfazerLigarArCondicionado() {
        controle.executar(new LigarArCondicionado(ar));
        System.out.println("[COMMAND] desfazer LigarArCondicionado");
        controle.desfazer();
        System.out.println("  -> ar ligado apos desfazer: " + ar.isLigado() + " (esperado: false)");
        assertFalse(ar.isLigado());
    }

    @Test
    public void deveDesfazerSequenciaDeComandos() {
        controle.executar(new LigarLampada(lampada));
        controle.executar(new LigarArCondicionado(ar));
        System.out.println("[COMMAND] desfazer sequencia: ar -> lampada");
        controle.desfazer(); // desfaz ar
        assertFalse(ar.isLigado());
        controle.desfazer(); // desfaz lampada
        System.out.println("  -> ar: " + ar.isLigado() + " | lampada: " + lampada.isLigada() + " (ambos false)");
        assertFalse(lampada.isLigada());
    }

    @Test
    public void deveRetornarFalseAoDesfazerSemHistorico() {
        System.out.println("[COMMAND] desfazer() sem historico");
        boolean resultado = controle.desfazer();
        System.out.println("  -> retornou: " + resultado + " (esperado: false)");
        assertFalse(resultado);
    }
}
