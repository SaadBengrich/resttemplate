package com.example.Client.repositories;

import com.example.Client.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository  extends JpaRepository<Car, Long> {
    // Méthode pour retrouver les voitures par clientId (champ dans l'entité Voiture)
    List<Car> findByClientId(Long clientId);
}
