package com.sofka.erplite.domain.shared.ports;

import java.util.Optional;

public interface UserCredentialPort<T> {
    public Optional<T> findByUsername(String username);
}
