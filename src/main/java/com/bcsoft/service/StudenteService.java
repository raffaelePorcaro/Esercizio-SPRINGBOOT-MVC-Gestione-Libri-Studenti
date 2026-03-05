package com.bcsoft.service;

import java.util.List;

import com.bcsoft.model.Studente;

public interface StudenteService {
	
	List<Studente> getAllStudenti();
	void saveStudente(Studente studente);
	Studente getStudenteById(int id);
	void deleteStudenteById(int id);
	

}
