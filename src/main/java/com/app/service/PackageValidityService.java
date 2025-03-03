package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.PackageValidity;
import com.app.repository.PackageValidityRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

@Service
public class PackageValidityService {
	@Autowired
	private PackageValidityRepository packageValidityRepository;
	
	public ObservableList<String> findAllNames() {
		List<PackageValidity> packageValidities = packageValidityRepository.findAll();
		ObservableList<String> names = FXCollections.observableArrayList();
		for(PackageValidity packageValidity : packageValidities) {
			names.add(packageValidity.getName());
		}
		return names;
	}

	public void savePackageValidity(PackageValidity packageValidity) {
		packageValidityRepository.save(packageValidity);
	}

	public PackageValidity findPackageValidityByName(String name) {
		return packageValidityRepository.findByName(name).orElse(null);
	}

	public PackageValidity updatePackageValidity(PackageValidity packageValidity, String newName) {
		packageValidity.setName(newName);
		return packageValidityRepository.save(packageValidity);
	}

	public void deletePackageValidity(PackageValidity packageValidity) {
		packageValidityRepository.delete(packageValidity);
	}
}