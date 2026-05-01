package receiver;

import model.Tarefa;
import java.util.*;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionar(String desc) {
        tarefas.add(new Tarefa(desc));
        System.out.println("Tarefa adicionada: " + desc);
    }

    public Tarefa removerUltima() {
        if (tarefas.isEmpty()) return null;
        Tarefa t = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + t.getDescricao());
        return t;
    }

    public void restaurar(Tarefa t) {
        if (t != null) {
            tarefas.add(t);
            System.out.println("Tarefa restaurada: " + t.getDescricao());
        }
    }

    public void concluir(String desc) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(desc)) {
                t.setConcluida(true);
                System.out.println("Tarefa concluída: " + desc);
                return;
            }
        }
    }

    public void desfazerConclusao(String desc) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(desc)) {
                t.setConcluida(false);
                System.out.println("Tarefa voltou para pendente: " + desc);
                return;
            }
        }
    }

    public void listar() {
        System.out.println("\nLista de tarefas:");
        for (Tarefa t : tarefas) {
            System.out.println(t);
        }
    }
}