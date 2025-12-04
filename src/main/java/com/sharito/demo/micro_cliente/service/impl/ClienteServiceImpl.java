package com.sharito.demo.micro_cliente.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sharito.demo.micro_cliente.dto.ClienteDto;
import com.sharito.demo.micro_cliente.entity.ClienteEntity;
import com.sharito.demo.micro_cliente.repository.ClienteRepository;
import com.sharito.demo.micro_cliente.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	@Override
	public ClienteDto crear(ClienteDto clienteDto) {
		if (this.clienteRepository.existsBycodigoCliente(clienteDto.getCodigoCliente())) {
			throw new IllegalArgumentException("ya existe alguien con este codigo de cliente");

		}
		ClienteEntity clienteEntity = new ClienteEntity();
		clienteEntity.setCodigoCliente(clienteDto.getCodigoCliente());
		clienteEntity.setNombres(clienteEntity.getNombres());
		clienteEntity.setPrimerApellido(clienteDto.getPrimerApellido());
		clienteEntity.setSegundoApellido(clienteDto.getSegundoApellido());
		clienteRepository.save(clienteEntity);
		return clienteDto;
	}

	@Override
	public ClienteDto actualizar(ClienteDto clienteDto, String codigoCliente) {
		verificarCliente(clienteDto, codigoCliente);

		ClienteEntity clienteEntity = clienteRepository.findByCodigoCliente(codigoCliente);
		clienteEntity.setCodigoCliente(clienteDto.getCodigoCliente());
		clienteEntity.setNombres(clienteDto.getNombres());
		clienteEntity.setPrimerApellido(clienteDto.getSegundoApellido());
		clienteEntity.setSegundoApellido(clienteDto.getSegundoApellido());
		clienteRepository.save(clienteEntity);
		return clienteDto;
	}

	public void verificarCliente(ClienteDto clienteDto, String codigoCliente) {
		if (clienteRepository.existsBycodigoCliente(codigoCliente)) {
			if (!clienteDto.getCodigoCliente().equals(codigoCliente)) {
				if (clienteRepository.existsBycodigoCliente(clienteDto.getCodigoCliente())) {
					throw new IllegalArgumentException("este codigo ya existe");
				}

			}

		} else {
			throw new IllegalArgumentException("no existe este codigo de cliente");
		}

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

	@Override
	public boolean existsBycodigoCliente(String codigoCliente) {
		return clienteRepository.existsBycodigoCliente(codigoCliente);
	}

}
