package casa;

public class Lampada {
    private String nome;
    private boolean ligada = false;

    public Lampada(String nome) { this.nome = nome; }

    public void ligar()    { ligada = true; }
    public void desligar() { ligada = false; }
    public boolean isLigada() { return ligada; }
    public String getNome()   { return nome; }
}
