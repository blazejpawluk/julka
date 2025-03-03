package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.User;
import com.app.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public Long authenticateUser(String login, String password) {
		if(password.equals(userRepository.findPasswordByLogin(login))) {
			return userRepository.findIdByLogin(login);
		} else {
			return null;
		}
	}

	public User findById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	public String getUserName(Long id) {
		User user = userRepository.findById(id).orElse(null);
		return user.getName() + " " + user.getSurname();
	}

	public List<User> findAll() {
		return userRepository.findAll();
	}

	public User updateUser(Long id, String login, String name, String surname) {
		User user = userRepository.findById(id).orElse(null);

		user.setLogin(login);
		user.setName(name);
		user.setSurname(surname);
		return userRepository.save(user);
	}

	public User changePassword(Long id, String prevPassword, String newPassword) {
		User user = userRepository.findById(id).orElse(null);

		if(!prevPassword.equals(user.getPassword())) {
			throw new IllegalArgumentException();
		}
		user.setPassword(newPassword);
		return userRepository.save(user);
	}

	public User saveUser(User user) {
		return userRepository.save(user);
	}

	public User updateUserData(User user, String name, String surname, String login, String type) {
		user.setName(name);
		user.setSurname(surname);
		user.setLogin(login);
		user.setType(type);
		return userRepository.save(user);
	}

	public void deleteUser(User user) {
		userRepository.delete(user);
	}
}