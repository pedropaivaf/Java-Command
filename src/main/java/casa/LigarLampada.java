package casa;

public class LigarLampada implements Comando {
    private Lampada lampada;
    public LigarLampada(Lampada lampada) { this.lampada = lampada; }

    @Override public void executar() { lampada.ligar(); }
    @Override public void desfazer() { lampada.desligar(); }
}
