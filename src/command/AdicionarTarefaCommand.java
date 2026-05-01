package command;

import receiver.GerenciadorTarefas;

public class AdicionarTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private String descricao;

    public AdicionarTarefaCommand(GerenciadorTarefas g, String d) {
        this.gerenciador = g;
        this.descricao = d;
    }

    public void execute() {
        gerenciador.adicionar(descricao);
    }

    public void undo() {
        gerenciador.removerUltima();
    }
}