package com.sofka.erplite.domain.interfaces;

public interface IMediator {
    <R> R send(ICommand<R> command);
    <R> R query(IQuery<R> query);
}
