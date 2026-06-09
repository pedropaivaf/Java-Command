package casa;

public class LigarArCondicionado implements Comando {
    private ArCondicionado ar;
    public LigarArCondicionado(ArCondicionado ar) { this.ar = ar; }

    @Override public void executar() { ar.ligar(); }
    @Override public void desfazer() { ar.desligar(); }
}
