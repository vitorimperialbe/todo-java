# ✅ Gerenciador de Tarefas — Java

Sistema de gerenciamento de tarefas (To-do List) desenvolvido em Java com arquitetura em camadas, aplicando conceitos de Programação Orientada a Objetos.

---

## 🛠️ Tecnologias

- **Java 21**
- Programação Orientada a Objetos (POO)
- Arquitetura em camadas (Model, Repository, Service, UI)

---

## 📂 Estrutura do Projeto

```
todo-java/
└── src/
    ├── model/
    │   └── Tarefa.java          # Entidade principal
    ├── repository/
    │   └── TarefaRepository.java # Armazenamento em memória
    ├── service/
    │   └── TarefaService.java   # Regras de negócio e validações
    └── ui/
        └── Main.java            # Interface com o usuário (terminal)
```

---

## ⚙️ Funcionalidades

- ✅ **Criar** tarefa com título e descrição
- 📋 **Listar** todas as tarefas com status
- ✏️ **Atualizar** título e descrição de uma tarefa
- ✔️ **Concluir** tarefa
- 🗑️ **Deletar** tarefa

---

## ▶️ Como executar

**Pré-requisitos:** Java 11+ instalado

```bash
# Clone o repositório
git clone https://github.com/vitorimperialbe/todo-java.git
cd todo-java

# Compile
javac -d out -sourcepath src src/model/Tarefa.java src/repository/TarefaRepository.java src/service/TarefaService.java src/ui/Main.java

# Execute
java -cp out ui.Main
```

---

## 📖 Conceitos aplicados

- **POO:** Encapsulamento, classes e objetos
- **Arquitetura em camadas:** separação de responsabilidades
- **Validações:** tratamento de entradas inválidas
- **Optional:** tratamento seguro de valores nulos
- **Stream API:** busca e filtragem de dados

---

## 👨‍💻 Autor

**Vitor Imperial Bertolli de Oliveira**  
Estudante de ADS — FATEC Ipiranga  
GitHub: [github.com/vitorimperialbe](https://github.com/vitorimperialbe)
