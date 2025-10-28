package com.afterhugging.afterhugging.global.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface SoftDeleteRepository<T, TD> extends JpaRepository<T, TD> {
	@Query("SELECT e FROM #{#entityName} e WHERE e.id = :id AND e.deleted = false")
	Optional<T> findActiveById(TD id);

}
