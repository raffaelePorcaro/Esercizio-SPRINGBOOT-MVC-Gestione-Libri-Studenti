package com.bcsoft.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bcsoft.model.Libro;


public interface LibroRepository extends JpaRepository<Libro, Integer> {
	
	
	Libro findByTitolo(String titolo);
	
	List<Libro> findAllByIdStudente(int idStudente);

}
