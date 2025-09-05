package com.automotivesaas.automotive_workshop_saas.core.domain.repository;


import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.data.domain.Pageable;

public interface ReactiveRepository<T> {
    Mono<T> findById(String id);
    Flux<T> findAll();
    Flux<T> findAll(Pageable pageable);
    Mono<T> save(T entity);
    Mono<Void> deleteById(String id);
    Mono<Boolean> existsById(String id);
    Mono<Long> count();
}