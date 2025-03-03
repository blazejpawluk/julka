package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Smell;
import com.app.repository.SmellRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class SmellService {
	@Autowired
	private SmellRepository smellRepository;
	
	public ObservableList<String> findAllNames() {
		List<Smell> smells = smellRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(Smell smell : smells) {
			names.add(smell.getName());
		}
		return names;
	}

	public void saveSmell(Smell smell) {
		smellRepository.save(smell);
	}

	public Smell findSmellByName(String name) {
		return smellRepository.findByName(name).orElse(null);
	}

	public Smell updateSmell(Smell smell, String newName) {
		smell.setName(newName);
		return smellRepository.save(smell);
	}

	public void deleteSmell(Smell smell) {
		smellRepository.delete(smell);
	}
}