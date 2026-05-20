package com.example.demo.config;

import com.example.demo.model.Patient;
import com.example.demo.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(PatientRepository repository) {
        return args -> {
            repository.save(new Patient(null, "John Doe", 45, "M", "Flu"));
            repository.save(new Patient(null, "Alice Smith", 30, "F", "Allergy"));
            repository.save(new Patient(null, "Bob Johnson", 60, "M", "Diabetes"));
        };
    }
}
