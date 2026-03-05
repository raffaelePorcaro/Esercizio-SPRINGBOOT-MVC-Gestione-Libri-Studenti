package com.bcsoft.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcsoft.model.Libro;
import com.bcsoft.repository.LibroRepository;

@Service //gestisce tutta la logica applicativa
public class LibroServiceImpl implements InterfacciaService<Libro> {

	@Autowired
	LibroRepository libroRepository;

	@Override
	public List<Libro> getAllObjects() {
		List<Libro> listaLibri = libroRepository.findAll();
		return listaLibri;
	}

	@Override
	public Libro getObjectById(int id) {
		/*
		 * findById() per evitare nullPointerException se il Libro è presente lo
		 * restituisce se NON è presente resituisci null
		 */
		Libro libro = libroRepository.findById(id).orElse(null);
		return libro;
	}

	@Override
	public void saveObject(Libro object) {
		libroRepository.save(object);

	}

	@Override
	public void deleteObjectById(int id) {
		libroRepository.deleteById(id);
	}

	
	public Libro findByTitolo(String titolo) {
		Libro libro = libroRepository.findByTitolo(titolo);
		return libro;
	}
	
	List<Libro> findAllByIdStudente(int idStudente){
		List<Libro> listaLibri = libroRepository.findAllByIdStudente(idStudente);
		return listaLibri;
	}
}
