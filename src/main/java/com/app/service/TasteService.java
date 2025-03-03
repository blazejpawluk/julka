package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Taste;
import com.app.repository.TasteRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class TasteService {
	@Autowired
	private TasteRepository tasteRepository;
	
	public ObservableList<String> findAllNames() {
		List<Taste> tastes = tasteRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(Taste taste : tastes) {
			names.add(taste.getName());
		}
		return names;
	}

	public void saveTaste(Taste taste) {
		tasteRepository.save(taste);
	}

	public Taste findTasteByName(String name) {
		return tasteRepository.findByName(name).orElse(null);
	}

	public Taste updateTaste(Taste taste, String newName) {
		taste.setName(newName);
		return tasteRepository.save(taste);
	}

	public void deleteTaste(Taste taste) {
		tasteRepository.delete(taste);
	}
}