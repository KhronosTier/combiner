package com.khronostier.combiner.dto;

import com.khronostier.combiner.model.enums.StatusServer;

import lombok.Data;

@Data
public class ServerResponseDTO {
	private Long id;
	private String serverName;
	private String ip;
	private StatusServer status;
}
