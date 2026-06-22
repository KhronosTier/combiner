package com.khronostier.combiner.model;

import com.khronostier.combiner.model.enums.StatusServer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tb_server")
@Data
public class Server {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "server_name", nullable = false)
	private String serverName;
	@Column(nullable = false, unique = true)
	private String ip;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private StatusServer status;
}
