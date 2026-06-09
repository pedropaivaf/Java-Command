package casa;

public class ArCondicionado {
    private String nome;
    private boolean ligado = false;

    public ArCondicionado(String nome) { this.nome = nome; }

    public void ligar()    { ligado = true; }
    public void desligar() { ligado = false; }
    public boolean isLigado() { return ligado; }
    public String getNome()   { return nome; }
}
