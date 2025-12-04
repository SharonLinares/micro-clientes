package com.sharito.demo.micro_cliente.service;

import java.util.List;

import com.sharito.demo.micro_cliente.dto.ClienteDto;

public interface ClienteService {

	public ClienteDto crear(ClienteDto clienteDto);

	public ClienteDto actualizar(ClienteDto clienteDto, String codigoCliente);

	public List<ClienteDto> consultarClientes();

	boolean existsBycodigoCliente(String codigoCliente);

	public void eliminar(Integer id);

}
