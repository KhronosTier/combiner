package com.khronostier.combiner.service;

import org.springframework.stereotype.Service;

import com.khronostier.combiner.dto.ServerRequestDTO;
import com.khronostier.combiner.dto.ServerResponseDTO;
import com.khronostier.combiner.model.Server;
import com.khronostier.combiner.model.enums.StatusServer;
import com.khronostier.combiner.repository.ServerRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServerService {
	private final ServerRepository serverRepository;
	
	@Transactional
	public ServerResponseDTO createServer(ServerRequestDTO dto) {
		if (serverRepository.existsByIp(dto.getIp())) {
			throw new RuntimeException("ip already in use!");
		}
		
		Server server = new Server();
		server.setServerName(dto.getServerName());
		server.setIp(dto.getIp());
		server.setStatus(StatusServer.INACTIVE);
		Server saved = serverRepository.save(server);
		
		ServerResponseDTO response = new ServerResponseDTO();
		response.setId(saved.getId());
		response.setServerName(saved.getServerName());
		response.setIp(saved.getIp());
		
		response.setStatus(saved.getStatus());
		return response;
	}
}
