package com.automotivesaas.automotive_workshop_saas.core.domain.repository;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.tenant.Tenant;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;


public interface TenantRepository extends ReactiveRepository<Tenant> {
    Mono<Tenant> findBySubdominio(String subdominio);
    Mono<Tenant> findByRuc(String ruc);
    Mono<Boolean> existsBySubdominio(String subdominio);
    Mono<Boolean> existsByRuc(String ruc);
    Flux<Tenant> findByPlan(Tenant.PlanType plan);
    Flux<Tenant> findByActivoTrue();
    Mono<Long> countByPlan(Tenant.PlanType plan);
}
