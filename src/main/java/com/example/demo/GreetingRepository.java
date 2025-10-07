package com.example.demo;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface GreetingRepository extends CrudRepository<GreetingEntity, Long> {
    Optional<GreetingEntity> findByName(String name);
}
