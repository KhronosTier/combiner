package com.khronostier.combiner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.khronostier.combiner.dto.ServerRequestDTO;
import com.khronostier.combiner.dto.ServerResponseDTO;
import com.khronostier.combiner.service.ServerService;
import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/servers")
@RequiredArgsConstructor
public class ServerController {
	private final ServerService serverService;
	
	@PostMapping
	public ResponseEntity<ServerResponseDTO> registerServer(@RequestBody ServerRequestDTO dto) {
		ServerResponseDTO newServer = serverService.createServer(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(newServer);
	}
}
