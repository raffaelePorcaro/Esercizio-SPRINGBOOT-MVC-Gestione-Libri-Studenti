package com.bcsoft.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bcsoft.model.Studente;


public interface StudenteRepository extends JpaRepository<Studente, Integer> {

}
