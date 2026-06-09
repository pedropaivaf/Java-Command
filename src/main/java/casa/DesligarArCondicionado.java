package casa;

public class DesligarArCondicionado implements Comando {
    private ArCondicionado ar;
    public DesligarArCondicionado(ArCondicionado ar) { this.ar = ar; }

    @Override public void executar() { ar.desligar(); }
    @Override public void desfazer() { ar.ligar(); }
}
