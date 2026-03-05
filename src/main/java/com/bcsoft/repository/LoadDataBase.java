package com.bcsoft.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bcsoft.model.Libro;
import com.bcsoft.model.Studente;

@Configuration
public class LoadDataBase {
	
	private static final Logger log = LoggerFactory.getLogger(LoadDataBase.class);
	
	/*
	 * CommandLineRunner è un'interfaccia funzionale di Spring Boot
	 * Rappresenta un componente messo a disposizione da Spring che tramite le repository
	 * inserisce i record, i dati nel database e controlla che tutti funzioni bene
	 * Salva in automatico i dati sul database
	 */
	@Bean
	CommandLineRunner initDataBase(StudenteRepository studenteRepository, LibroRepository libroRepository) {
		return args ->{
			try {
//				log.info("Caricamento dati: " + studenteRepository.save(new Studente("Paola", "Verde", "paolaverde@gmail.com")));
//				
//				log.info("Caricamento dati: " + libroRepository.save(new Libro("I promessi Sposi", 1)));
//				log.info("Caricamento dati: " + libroRepository.save(new Libro("Il Signore degli Anelli", 1)));
//				log.info("Caricamento dati: " + libroRepository.save(new Libro("Orgoglio e Pregiudizio", 1)));
//				log.info("Caricamento dati: " + libroRepository.save(new Libro("Harry Potter e la pietra filosofale", 2)));
//				log.info("Caricamento dati: " + libroRepository.save(new Libro("Il nome della rosa", 2)));
			}catch(Exception e) {
				e.printStackTrace();
				log.info("Caricamento non riuscito" + e.getClass().getSimpleName());
			}
			
			String titolo = "Il Signore degli Anelli";
			log.info("Trovo il libro con titolo " + titolo + ": " + libroRepository.findByTitolo(titolo));
			
//			Studente cercaStudente = studenteRepository.findById(1).orElse(null);
//			log.info("Caricamento dati: " + libroRepository.save(new Libro("I promessi Sposi 2", cercaStudente)));
//			int idStudente = cercaStudente.getId(); 
			
			log.info("Trovo tutti i libri dello Studente con id 1" + libroRepository.findAllByIdStudente(1));
			
		};
	}

}
