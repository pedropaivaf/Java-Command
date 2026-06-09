package casa;

import java.util.ArrayDeque;
import java.util.Deque;

public class ControleRemoto {
    private Deque<Comando> historico = new ArrayDeque<>();

    public void executar(Comando comando) {
        comando.executar();
        historico.push(comando);
    }

    public boolean desfazer() {
        if (historico.isEmpty()) return false;
        historico.pop().desfazer();
        return true;
    }

    public int totalNoHistorico() { return historico.size(); }
}
