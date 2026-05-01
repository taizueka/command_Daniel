package command;

import receiver.GerenciadorTarefas;
import model.Tarefa;

public class RemoverUltimaTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private Tarefa removida;

    public RemoverUltimaTarefaCommand(GerenciadorTarefas g) {
        this.gerenciador = g;
    }

    public void execute() {
        removida = gerenciador.removerUltima();
    }

    public void undo() {
        gerenciador.restaurar(removida);
    }
}