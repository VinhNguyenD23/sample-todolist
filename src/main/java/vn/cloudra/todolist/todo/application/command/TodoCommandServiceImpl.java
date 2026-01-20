package vn.cloudra.todolist.todo.application.command;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.cloudra.todolist.todo.api.dto.TodoResponse;
import vn.cloudra.todolist.todo.application.TodoMapper;
import vn.cloudra.todolist.todo.application.command.dto.TodoCreateCommand;
import vn.cloudra.todolist.todo.application.command.dto.TodoUpdateCommand;
import vn.cloudra.todolist.todo.application.exception.TodoNotFoundException;
import vn.cloudra.todolist.todo.domain.Todo;
import vn.cloudra.todolist.todo.domain.TodoStatus;
import vn.cloudra.todolist.todo.infra.TodoRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class TodoCommandServiceImpl implements TodoCommandService {
    private final TodoRepository todoRepository;

    @Override
    public TodoResponse createTodo(TodoCreateCommand command) {
        Todo todo = new Todo();
        todo.setTitle(normalizeTitle(command.title()));
        todo.setDescription(normalizeOptional(command.description()));
        todo.setStatus(normalizeStatus(command.status()));
        return TodoMapper.toResponse(todoRepository.save(todo));
    }

    @Override
    public TodoResponse updateTodo(Long id, TodoUpdateCommand command) {
        Todo todo = findTodo(id);
        if (command.title() != null) {
            todo.setTitle(normalizeTitle(command.title()));
        }
        if (command.description() != null) {
            todo.setDescription(normalizeOptional(command.description()));
        }
        if (command.status() != null) {
            todo.setStatus(normalizeStatus(command.status()));
        }
        return TodoMapper.toResponse(todo);
    }

    @Override
    public void deleteTodo(Long id) {
        Todo todo = findTodo(id);
        todoRepository.delete(todo);
    }

    private Todo findTodo(Long id) {
        return todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
    }

    private String normalizeTitle(String value) {
        if (value == null || value.isBlank()) {
            return "Untitled";
        }
        return value.trim();
    }

    private String normalizeOptional(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isBlank() ? null : trimmed;
    }

    private TodoStatus normalizeStatus(TodoStatus status) {
        return status == null ? TodoStatus.TODO : status;
    }
}
