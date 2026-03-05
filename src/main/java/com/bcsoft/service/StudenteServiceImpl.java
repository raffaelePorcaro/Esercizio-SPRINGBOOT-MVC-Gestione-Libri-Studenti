package com.bcsoft.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcsoft.model.Studente;
import com.bcsoft.repository.StudenteRepository;

/*
 * @Service indica che è una classe intermedia con metodi di utilità
 * implementa ed espone le finzionalità dell'applicazione
 * 
 * Controller -> Service -> Repository -> Database
 * Controller: gestisce le richeste HTTP
 * Service: contiene la logica applicativa
 * Repository: comunica col database
 */
@Service
public class StudenteServiceImpl implements StudenteService {

	@Autowired
	private StudenteRepository studenteRepository;
	
	@Override
	public List<Studente> getAllStudenti() {
		return studenteRepository.findAll();
	}

	@Override
	public void saveStudente(Studente studente) {
		this.studenteRepository.save(studente);	
	}

	@Override
	public Studente getStudenteById(int id) {
		//Optional rappresenta oggetti che possono assumere valori null
		//ci permette di gestire in modo sicuro eventuali valori null, lanciando una eccezione
		Optional<Studente> optional = studenteRepository.findById(id);
		Studente studente = null;
		
		/*
		 * Optional ha vari metodi che astraggono il controllo sul valore null
		 * isPresent() ritorna true se Optional contiene l'oggetto, false se è vuoto
		 * get() restituisce lo Studente contenuto, otteniamo l'oggetto
		 */
		if(optional.isPresent()) {
			studente = optional.get();
		}else {
			throw new RuntimeException("Lo studente con id: " + id + " non è stato trovato");
		}
		return studente;
	}

	@Override
	public void deleteStudenteById(int id) {
		this.studenteRepository.deleteById(id);		
	}

}
