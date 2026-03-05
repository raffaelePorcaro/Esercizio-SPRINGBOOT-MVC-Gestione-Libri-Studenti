package com.bcsoft.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Libro {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String titolo;

	@Column(name = "id_studente")
	@Nullable // permette il valore null
	private int idStudente; // salvare la chiave esterna

	@ManyToOne
	@JoinColumn(name = "id_studente", insertable = false, updatable = false, nullable = true)
	private Studente studente; // leggere l'oggetto

	public Libro() {
		super();
	}

	public Libro(String titolo, int idStudente) {
		super();
		this.titolo = titolo;
		this.idStudente = idStudente;
	}

	public Libro(String titolo, Studente studente) {
		super();
		this.titolo = titolo;
		this.studente = studente;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public int getIdStudente() {
		return idStudente;
	}

	public void setIdStudente(int idStudente) {
		this.idStudente = idStudente;
	}

	public Studente getStudente() {
		return studente;
	}

	public void setStudente(Studente studente) {
		this.studente = studente;
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titolo=" + titolo + "]";
	}

}
