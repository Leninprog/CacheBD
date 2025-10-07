package com.example.demo;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    @Autowired
    private GreetingRepository greetingRepository;

    @Cacheable(value = "greetings", key = "#name")
    public GreetingEntity getGreetingByName(String name) {
        Optional<GreetingEntity> opt = greetingRepository.findByName(name);
        if (opt.isPresent()) {
            return opt.get();
        }

        // Si no existe, se crea y guarda en la BD
        String content = String.format("Hello, %s!", name);
        GreetingEntity ge = new GreetingEntity(name, content);
        return greetingRepository.save(ge);
    }
}
