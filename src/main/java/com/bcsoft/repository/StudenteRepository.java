package com.bcsoft.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bcsoft.model.Studente;

/*
 * JpaRepository è l'interfaccia che permette di gestire il database tramite gli
 * oggetti Java senza scrivere codice 
 * 
 * Questa interfaccia serva a JPA per gestire i dati del database
 * Estende l'interfaccia JpaRepository e tramite generics, vuole che gli passiamo
 * il model (nel nostro caso la classe Studente, quella annotata con @Entity e che 
 * corrisponde alla tabella nel database) e poi il tipo di dato dell'ID, della
 * chiave primaria (nel nostro caso è int ma si utilizza Integer perchè si lavora
 * con gli oggetti (wrapper) e non con i dati di tipo primitivo)
 */

public interface StudenteRepository extends JpaRepository<Studente, Integer> {

}
