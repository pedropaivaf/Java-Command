package casa;

public class DesligarLampada implements Comando {
    private Lampada lampada;
    public DesligarLampada(Lampada lampada) { this.lampada = lampada; }

    @Override public void executar() { lampada.desligar(); }
    @Override public void desfazer() { lampada.ligar(); }
}
