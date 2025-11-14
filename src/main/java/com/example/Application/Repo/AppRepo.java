package com.example.Application.Repo;

import com.example.Application.model.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppRepo extends JpaRepository<Form, Long> {
}
