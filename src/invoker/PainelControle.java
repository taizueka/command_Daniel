package invoker;

import command.Command;
import java.util.*;

public class PainelControle {
    private Stack<Command> historico = new Stack<>();
    private Queue<Command> fila = new LinkedList<>();

    public void executarComando(Command c) {
        c.execute();
        historico.push(c);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            Command c = historico.pop();
            System.out.println("\nDesfazendo último comando...");
            c.undo();
        }
    }

    public void adicionarNaFila(Command c) {
        fila.add(c);
        System.out.println("Comando adicionado na fila.");
    }

    public void processarFila() {
        System.out.println("\nProcessando fila...");
        while (!fila.isEmpty()) {
            Command c = fila.poll();
            c.execute();
            historico.push(c);
        }
    }
}