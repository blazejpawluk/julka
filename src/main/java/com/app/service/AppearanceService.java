package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Appearance;
import com.app.repository.AppearanceRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class AppearanceService {
	@Autowired
	private AppearanceRepository appearanceRepository;
	
	public ObservableList<String> findAllNames() {
		List<Appearance> appearances = appearanceRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(Appearance appearance : appearances) {
			names.add(appearance.getName());
		}
		return names;
	}

	public Appearance saveAppearance(Appearance appearance) {
		return appearanceRepository.save(appearance);
	}

	public Appearance findAppearanceByName(String name) {
		return appearanceRepository.findByName(name).orElse(null);
	}

	public Appearance updateAppearance(Appearance appearance, String newName) {
		appearance.setName(newName);
		return appearanceRepository.save(appearance);
	}

	public void deleteAppearance(Appearance appearance) {
		appearanceRepository.delete(appearance);
	}
}