package vn.cloudra.todolist.auth.application.command;

import vn.cloudra.todolist.auth.application.command.dto.LoginCommand;
import vn.cloudra.todolist.auth.application.command.dto.SignUpCommand;
import vn.cloudra.todolist.auth.application.query.dto.AuthSessionView;

public interface AuthCommandService {
    AuthSessionView signUp(SignUpCommand command);

    AuthSessionView login(LoginCommand command);
}
