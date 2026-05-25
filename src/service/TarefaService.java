package service;

import model.Tarefa;
import repository.TarefaRepository;
import java.util.List;
import java.util.Optional;

public class TarefaService {
    private TarefaRepository repository = new TarefaRepository();

    public Tarefa criar(String titulo, String descricao) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        return repository.salvar(titulo.trim(), descricao.trim());
    }

    public List<Tarefa> listarTodas() {
        return repository.listarTodas();
    }

    public Optional<Tarefa> buscarPorId(int id) {
        return repository.buscarPorId(id);
    }

    public boolean atualizar(int id, String novoTitulo, String novaDescricao) {
        if (novoTitulo == null || novoTitulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        return repository.atualizar(id, novoTitulo.trim(), novaDescricao.trim());
    }

    public boolean concluir(int id) {
        return repository.concluir(id);
    }

    public boolean deletar(int id) {
        return repository.deletar(id);
    }
}
