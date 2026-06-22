package com.khronostier.combiner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khronostier.combiner.model.Server;

public interface ServerRepository extends JpaRepository<Server, Long>{
	boolean existsByIp(String ip);
}
