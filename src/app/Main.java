package app;

import receiver.GerenciadorTarefas;
import invoker.PainelControle;
import command.*;

public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas g = new GerenciadorTarefas();
        PainelControle painel = new PainelControle();

        // Etapa 1
        painel.executarComando(new AdicionarTarefaCommand(g, "Estudar Command"));
        painel.executarComando(new AdicionarTarefaCommand(g, "Implementar exercício"));
        painel.executarComando(new ConcluirTarefaCommand(g, "Estudar Command"));

        // Etapa 2
        painel.desfazerUltimoComando();

        // Etapa 3
        painel.adicionarNaFila(new AdicionarTarefaCommand(g, "Revisar Observer"));
        painel.adicionarNaFila(new AdicionarTarefaCommand(g, "Estudar Chain of Responsibility"));
        painel.adicionarNaFila(new ConcluirTarefaCommand(g, "Implementar exercício"));
        painel.processarFila();

        // Etapa 4
        g.listar();
    }
}
