package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Structure;
import com.app.repository.StructureRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class StructureService {
	@Autowired
	private StructureRepository structureRepository;
	
	public ObservableList<String> findAllNames() {
		List<Structure> structures = structureRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(Structure structure : structures) {
			names.add(structure.getName());
		}
		return names;
	}

	public void saveStructure(Structure structure) {
		structureRepository.save(structure);
	}
}