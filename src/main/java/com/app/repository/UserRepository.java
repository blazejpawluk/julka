package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	@Query("SELECT password FROM User WHERE login=:login")
	public String findPasswordByLogin(@Param("login") String login);

	@Query("SELECT id FROM User WHERE login=:login")
	public Long findIdByLogin(@Param("login") String login);

	public Optional<User> findById(Long id);

	public List<User> findAll();
}