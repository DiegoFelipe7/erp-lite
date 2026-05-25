package com.sofka.erplite.infrastructure.adapter.redis;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Servicio genérico para manejo de caché con Redis
 * Proporciona métodos reutilizables para operaciones de caché comunes
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CacheService {

    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Obtiene un valor del caché o ejecuta el supplier si no existe
     *
     * @param cacheKey  Clave del caché
     * @param supplier  Función que obtiene el valor si no está en caché
     * @param ttl       Tiempo de vida del caché
     * @param <T>       Tipo del valor
     * @return Optional con el valor
     */
    public <T> Optional<T> getOrFetch(
            String cacheKey,
            Supplier<Optional<T>> supplier,
            Duration ttl
    ) {
        try {
            Object cached = redisTemplate.opsForValue().get(cacheKey);

            if (cached != null) {
                log.debug("Cache hit for key: {}", cacheKey);
                @SuppressWarnings("unchecked")
                T value = (T) cached;
                return Optional.of(value);
            }

            log.debug("Cache miss for key: {}", cacheKey);
            Optional<T> result = supplier.get();

            result.ifPresent(value -> {
                redisTemplate.opsForValue().set(cacheKey, value, ttl);
                log.debug("Value cached for key: {}", cacheKey);
            });

            return result;
        } catch (Exception e) {
            log.error("Error in cache operation for key: {}", cacheKey, e);
            return supplier.get();
        }
    }

    /**
     * Obtiene una lista del caché o ejecuta el supplier si no existe
     *
     * @param cacheKey Clave del caché
     * @param supplier Función que obtiene la lista si no está en caché
     * @param ttl      Tiempo de vida del caché
     * @param <T>      Tipo de elementos de la lista
     * @return Lista de valores
     */
    public <T> List<T> getOrFetchList(
            String cacheKey,
            Supplier<List<T>> supplier,
            Duration ttl
    ) {
        try {
            Object cached = redisTemplate.opsForList().range(cacheKey , 0 , -1);

            if (cached != null) {
                log.debug("Cache hit for list key: {}", cacheKey);
                @SuppressWarnings("unchecked")
                List<T> value = (List<T>) cached;
                return value;
            }

            log.debug("Cache miss for list key: {}", cacheKey);
            List<T> result = supplier.get();

            if (!result.isEmpty()) {
                redisTemplate.opsForValue().set(cacheKey, result, ttl);
                log.debug("List cached for key: {} ({} items)", cacheKey, result.size());
            }

            return result;
        } catch (Exception e) {
            log.error("Error in cache operation for list key: {}", cacheKey, e);
            return supplier.get();
        }
    }

    /**
     * Invalida una entrada del caché
     *
     * @param cacheKey Clave del caché a invalidar
     */
    public void evict(String cacheKey) {
        try {
            redisTemplate.delete(cacheKey);
            log.debug("Cache evicted for key: {}", cacheKey);
        } catch (Exception e) {
            log.error("Error evicting cache for key: {}", cacheKey, e);
        }
    }

    /**
     * Invalida múltiples entradas del caché por patrón
     *
     * @param pattern Patrón de claves a invalidar (ej: "products:*")
     */
    public void evictByPattern(String pattern) {
        try {
            var keys = redisTemplate.keys(pattern);
            if (keys != null && !keys.isEmpty()) {
                redisTemplate.delete(keys);
                log.debug("Cache evicted for pattern: {} ({} keys)", pattern, keys.size());
            }
        } catch (Exception e) {
            log.error("Error evicting cache by pattern: {}", pattern, e);
        }
    }
}
