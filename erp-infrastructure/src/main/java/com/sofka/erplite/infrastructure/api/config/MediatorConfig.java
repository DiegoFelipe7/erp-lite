package com.sofka.erplite.infrastructure.api.config;

import com.sofka.erplite.domain.interfaces.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
@Slf4j
public class MediatorConfig {
    @Bean
    public IMediator mediator(
            List<ICommandHandler<?, ?>> commandHandlers,
            List<IQueryHandler<?, ?>> queryHandlers
    ) {
        Map<Class<?>, ICommandHandler<?, ?>> commandRegistry = new ConcurrentHashMap<>();
        Map<Class<?>, IQueryHandler<?, ?>> queryRegistry = new ConcurrentHashMap<>();

        commandHandlers.forEach(handler -> commandRegistry.put(handler.getCommandType(), handler));
        queryHandlers.forEach(handler -> queryRegistry.put(handler.getQueryType(), handler));

        return new IMediator() {

            @SuppressWarnings("unchecked")
            @Override
            public <R> R send(ICommand<R> command) {
                ICommandHandler<ICommand<R>, R> handler = (ICommandHandler<ICommand<R>, R>) commandRegistry.get(command.getClass());

                if (handler == null) {
                    throw new IllegalArgumentException(
                            "Handler no registrado para command: " + command.getClass().getSimpleName());
                }

                return handler.handle(command);
            }

            @SuppressWarnings("unchecked")
            @Override
            public <R> R query(IQuery<R> query) {
                IQueryHandler<IQuery<R>, R> handler =
                        (IQueryHandler<IQuery<R>, R>) queryRegistry.get(query.getClass());

                if (handler == null) {
                    throw new IllegalArgumentException(
                            "Handler no registrado para query: " + query.getClass().getSimpleName());
                }

                return handler.handle(query);
            }
        };
    }

}
