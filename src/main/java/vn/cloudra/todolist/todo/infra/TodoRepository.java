package vn.cloudra.todolist.todo.infra;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.cloudra.todolist.todo.domain.Todo;
import vn.cloudra.todolist.todo.domain.TodoStatus;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findAllByStatus(TodoStatus status);
}
