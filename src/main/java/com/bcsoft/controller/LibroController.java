package com.bcsoft.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.bcsoft.service.LibroServiceImpl;
import com.bcsoft.EsempiomvcApplication;
import com.bcsoft.model.Libro;

@Controller
public class LibroController {
	
	private static final Logger log = LoggerFactory.getLogger(EsempiomvcApplication.class);

	@Autowired
	private LibroServiceImpl libroService;
	
	/*
	 * ModelAndView è una classe di Spring MVC che specifica i model (i dati) e le viste (le 
	 * pagine web), serve per combinare i dati da passare alla vista (model) con le pagine
	 * HTML (view)
	 * 
	 * addObject() aggiunge al modello il nome listaLibri associato alla lista ottenuta
	 * La view potrà accedere a questa variabile listaLibri 
	 * 
	 * setViewName() indica a Spring quale template mostrare
	 * 
	 * return modelAndView -> restituisce l'oggetto contenente i dati (listaLibri) e la 
	 * vista (listaLibri.html)
	 */
	
	@RequestMapping("/findAllLibri")
	public ModelAndView findAllLibri() {
		ModelAndView modelAndView = new ModelAndView();
		log.info("Recupero la lista dei libri");
		List<Libro> listaLibri = libroService.getAllObjects();
		modelAndView.addObject("listaLibri", listaLibri); //la lista è aggiunta al model con il nome "listaLibri"
		modelAndView.setViewName("listaLibri.html");
		return modelAndView; //dati e pagina web
	}
	
}
