package repository;

import model.Tarefa;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TarefaRepository {
    private List<Tarefa> tarefas = new ArrayList<>();
    private int proximoId = 1;

    public Tarefa salvar(String titulo, String descricao) {
        Tarefa tarefa = new Tarefa(proximoId++, titulo, descricao);
        tarefas.add(tarefa);
        return tarefa;
    }

    public List<Tarefa> listarTodas() {
        return new ArrayList<>(tarefas);
    }

    public Optional<Tarefa> buscarPorId(int id) {
        return tarefas.stream().filter(t -> t.getId() == id).findFirst();
    }

    public boolean atualizar(int id, String novoTitulo, String novaDescricao) {
        Optional<Tarefa> tarefa = buscarPorId(id);
        if (tarefa.isPresent()) {
            tarefa.get().setTitulo(novoTitulo);
            tarefa.get().setDescricao(novaDescricao);
            return true;
        }
        return false;
    }

    public boolean concluir(int id) {
        Optional<Tarefa> tarefa = buscarPorId(id);
        if (tarefa.isPresent()) {
            tarefa.get().setConcluida(true);
            return true;
        }
        return false;
    }

    public boolean deletar(int id) {
        return tarefas.removeIf(t -> t.getId() == id);
    }
}
