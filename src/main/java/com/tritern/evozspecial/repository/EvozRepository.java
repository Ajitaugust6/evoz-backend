package com.tritern.evozspecial.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tritern.evozspecial.entity.EvozEntity;

@Repository
public interface EvozRepository extends JpaRepository<EvozEntity, Long> {

	public boolean existsByEmail(String email);

	@Query(value = "SELECT * FROM evoztable WHERE emailid=?1", nativeQuery = true)
	EvozEntity findByEmail(String email);

	@Query(value = "SELECT * FROM evoztable WHERE name=?1", nativeQuery = true)
	EvozEntity findByName(String name);

	@Query(
		value = "SELECT * FROM evoztable WHERE name LIKE CONCAT('%', ?1, '%') OR username LIKE CONCAT('%', ?1, '%') OR emailid LIKE CONCAT('%', ?1, '%')",
		countQuery = "SELECT count(*) FROM evoztable WHERE name LIKE CONCAT('%', ?1, '%') OR username LIKE CONCAT('%', ?1, '%') OR emailid LIKE CONCAT('%', ?1, '%')",
		nativeQuery = true
	)
	public Page<EvozEntity> searchUsers(String keyword, Pageable pageable);

	// REPLACED: searchLength has been replaced with this optimized count query
	@Query(
		value = "SELECT count(*) FROM evoztable WHERE name LIKE CONCAT('%', ?1, '%') OR username LIKE CONCAT('%', ?1, '%') OR emailid LIKE CONCAT('%', ?1, '%')",
		nativeQuery = true
	)
	public Integer countSearchUsers(String keyword);
}