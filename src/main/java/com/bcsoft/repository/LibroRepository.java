package com.bcsoft.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bcsoft.model.Libro;


public interface LibroRepository extends JpaRepository<Libro, Integer> {
	
	//Metodi personalizzati
	/*
	 * Spring Data JPA permette di definire metodi astratti nell'interfaccia repository
	 * senza scrivere codice, verrà analizzato il nome del metodo e costruisce in
	 * automatico la query che hibernate traduce in SQL
	 * 
	 * Utilizzare la CamelCase
	 * find -> per le operazioni di ricerca
	 * By -> separare il verbo dalla condizione
	 * IdStudente -> nome della prorpeità 
	 * 
	 * SELECT * FROM libro WHERE titolo = "..."
	 */
	
	Libro findByTitolo(String titolo);
	
	List<Libro> findAllByIdStudente(int idStudente);

}
