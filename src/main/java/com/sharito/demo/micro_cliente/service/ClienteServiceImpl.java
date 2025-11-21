package com.sharito.demo.micro_cliente.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharito.demo.micro_cliente.dto.ClienteDto;
import com.sharito.demo.micro_cliente.entity.ClienteEntity;
import com.sharito.demo.micro_cliente.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	@Override
	public ClienteDto crear(ClienteDto clienteDto) {
		ClienteEntity clienteEntity = new ClienteEntity();
		clienteEntity.setCodigoCliente(clienteDto.getCodigoCliente());
		clienteEntity.setNombres(clienteEntity.getNombres());
		clienteEntity.setPrimerApellido(clienteDto.getPrimerApellido());
		clienteEntity.setSegundoApellido(clienteDto.getSegundoApellido());
		
		if (this.clienteRepository.existsBycodigoCliente(clienteDto.getCodigoCliente())) {
			clienteRepository.save(clienteEntity);
		}else {
			throw new IllegalArgumentException("ya existe alguien con este codigo de cliente");
		}
	
		return clienteDto;
	}

	@Override
	public ClienteDto actualizar(ClienteDto clienteDto, Integer id) {
		ClienteEntity clienteEntity = clienteRepository.findById(id).orElse(null);
		if (clienteEntity != null) {
			clienteEntity.setCodigoCliente(clienteDto.getCodigoCliente());
			clienteEntity.setNombres(clienteEntity.getNombres());
			clienteEntity.setPrimerApellido(clienteDto.getPrimerApellido());
			clienteEntity.setSegundoApellido(clienteDto.getSegundoApellido());
			clienteRepository.save(clienteEntity);

		}

		return clienteDto;
	}

	@Override
	public List<ClienteDto> consultarClientes() {
		List<ClienteEntity> clientesEntity = clienteRepository.findAll();
		List<ClienteDto> clientesDto = new ArrayList<>();
		for (ClienteEntity clienteEntity : clientesEntity) {
			ClienteDto clienteDto = new ClienteDto();
			clienteDto.setCodigoCliente(clienteEntity.getCodigoCliente());
			clienteDto.setNombres(clienteEntity.getNombres());
			clienteDto.setPrimerApellido(clienteEntity.getPrimerApellido());
			clienteDto.setSegundoApellido(clienteEntity.getSegundoApellido());
			clientesDto.add(clienteDto);
		}
		return clientesDto;
	}

	@Override
	public void eliminar(Integer id) {
		if (clienteRepository.existsById(id)) {
			clienteRepository.deleteById(id);
		}

	}

}
