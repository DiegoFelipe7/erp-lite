package com.sofka.erplite.domain.interfaces;

public interface ICommandHandler<C extends ICommand<R>, R> {
    R handle(C command);
    Class<C> getCommandType();
}
