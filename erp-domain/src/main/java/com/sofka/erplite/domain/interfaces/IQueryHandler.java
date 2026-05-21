package com.sofka.erplite.domain.interfaces;

public interface IQueryHandler<Q extends IQuery<R>, R> {
    R handle(Q query);
    Class<Q> getQueryType();
}
