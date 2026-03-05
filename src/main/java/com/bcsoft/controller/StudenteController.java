package com.bcsoft.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bcsoft.service.StudenteService;
import com.bcsoft.EsempiomvcApplication;
import com.bcsoft.model.Studente;

@Controller
public class StudenteController {
	
	/*
	 * Un Logger è uno strumento che serve per registrare le informazioni o eventuali errori,
	 * stampare i messaggi di log in console
	 * La classe Logger ci consente di creare e registrare un nuovo logger attraverso il metodo 
	 * getLogger(), associtao alla classe EsempiomvcApplication
	 * Serve per controllare il flusso, per monitorare e per il debug
	 */
	private static final Logger logger = LoggerFactory.getLogger(EsempiomvcApplication.class);
	
	@Autowired
	private StudenteService studenteService;
	
	//Quando l'utente va sull'URL principale
	//Browser "/" -> Controller (homePage) -> Service (getAllStudenti) -> Repository ->
				//-> Database -> Model -> View (index.html) mostra la pagina web
	//http://localhost:8080/
	@RequestMapping("/")
	public String homePage(Model model) {
		//info() scrive il messaggio in console
		logger.info("La pagina iniziale è stata caricata");
		//tramite il metodo getAllStudenti() il service recupare tutti gli studenti dal database
		//la lista viene inserita nel Model con nome "listStudenti"
		//riusciremo a vedere la lista nella view
		model.addAttribute("listStudenti", studenteService.getAllStudenti());
		return "index"; //src/main/resources/templates/index.html
	}
	
	@RequestMapping("/studenteForm")
	public String studenteForm(Model model) {
		logger.info("Pagina Form caricata");
		Studente studente = new Studente();
		model.addAttribute("studente", studente);
		return "form"; //src/main/resources/templates/form.html
	}
	
	
	@RequestMapping(value = "/studenteSalvato", method = RequestMethod.POST)
	//@ModelAttribute prende i dati dal form e li inserisce nell'oggetto studente
	//serve per legare i dati, associa i campi del form (nome, cognome, email) alle
	//proprietà dell'oggetto studente
	public String salvaStudente(@ModelAttribute("studente") Studente studente) {
		studenteService.saveStudente(studente);
		logger.info("Lo studente con id " + studente.getId() + " è stato inserito con successo");
		return "redirect:/"; //dopo aver salvato lo studente siamo riportati alla Home Page
	}
	
	/*
	 * @GetMapping("/eliminaStudente/{id}")
	 * mappa le richiesta HTTP GET all'URl /eliminaStudente/{id}
	 * {id} è un Path variable cioè un valore dinamico
	 */
	@GetMapping("/eliminaStudente/{id}")
	public String eliminaStudente(@PathVariable(value = "id") int id) {
		logger.info("Lo studente con id " + id + " è stato cancellato");
		this.studenteService.deleteStudenteById(id);
		return "redirect:/";
	}
	
	
	@GetMapping("/aggiornaStudente/{id}")
	public String aggiornaStudente(@PathVariable(value = "id") int id, Model model) {
		logger.info("Lo studente con id " + id + " è stato aggiornato");
		Studente studente = studenteService.getStudenteById(id);
		model.addAttribute("studente", studente);
		return "aggiornamento";
	}
	
	

}
