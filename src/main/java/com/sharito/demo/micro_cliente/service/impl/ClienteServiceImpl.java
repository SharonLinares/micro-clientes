package com.sharito.demo.micro_cliente.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharito.demo.micro_cliente.dto.ClienteDto;
import com.sharito.demo.micro_cliente.entity.ClienteEntity;
import com.sharito.demo.micro_cliente.repository.ClienteRepository;
import com.sharito.demo.micro_cliente.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

	private ClienteRepository clienteRepository;

	public ClienteServiceImpl(ClienteRepository clienteRepository) {
		super();
		this.clienteRepository = clienteRepository;
	}

	@Override
	public ClienteDto crear(ClienteDto clienteDto) {
		if (clienteRepository.existsBycodigoCliente(clienteDto.getCodigoCliente())) {
			throw new IllegalArgumentException("este cliente YA existe");
		}

		ClienteEntity cliente = dtoToEntity(clienteDto);
		ClienteEntity clienteGuardado = clienteRepository.save(cliente);

		return entityToDto(clienteGuardado);
	}

	@Override
	public ClienteDto actualizar(ClienteDto clienteDto, String codigoCliente) {
		if (!clienteRepository.existsBycodigoCliente(codigoCliente)) {
			throw new IllegalArgumentException("este cliente NO existe");
		}
		if (!codigoCliente.equals(clienteDto.getCodigoCliente())) {
			if (clienteRepository.existsBycodigoCliente(clienteDto.getCodigoCliente())) {
				throw new IllegalArgumentException("este codigo de cliente YA existe");
			}
		}

		ClienteEntity clienteActualizado = dtoToEntity(clienteDto);

		ClienteEntity clienteGuardado = clienteRepository.save(clienteActualizado);

		return entityToDto(clienteGuardado);
	}

	@Override
	public List<ClienteDto> consultarClientes() {
		List<ClienteEntity> entities = clienteRepository.findAll();
		List<ClienteDto> dtos = new ArrayList<>();
		for (ClienteEntity clienteEntity : entities) {
			ClienteDto cliente = entityToDto(clienteEntity);
			dtos.add(cliente);
		}

		return dtos;
	}

	@Override
	public boolean existsBycodigoCliente(String codigoCliente) {
		return clienteRepository.existsBycodigoCliente(codigoCliente);
	}

	@Override
	public void eliminar(Integer id) {
		if (!clienteRepository.existsById(id)) {
			throw new IllegalArgumentException("este cliente NO existe");
		}
		clienteRepository.deleteById(id);

	}

	public ClienteDto entityToDto(ClienteEntity clienteEntity) {
		ClienteDto clienteDto = new ClienteDto();
		clienteDto.setId(clienteEntity.getId());
		clienteDto.setCodigoCliente(clienteEntity.getCodigoCliente());
		clienteDto.setNombres(clienteEntity.getNombres());
		clienteDto.setPrimerApellido(clienteEntity.getPrimerApellido());
		clienteDto.setSegundoApellido(clienteEntity.getSegundoApellido());

		return clienteDto;
	}

	public ClienteEntity dtoToEntity(ClienteDto clienteDto) {

		ClienteEntity clienteEntity = new ClienteEntity();
		clienteEntity.setId(clienteDto.getId());
		clienteEntity.setCodigoCliente(clienteDto.getCodigoCliente());
		clienteEntity.setNombres(clienteDto.getNombres());
		clienteEntity.setPrimerApellido(clienteDto.getPrimerApellido());
		clienteEntity.setSegundoApellido(clienteDto.getSegundoApellido());

		return clienteEntity;
	}

}
