package com.sharito.demo.micro_cliente.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharito.demo.micro_cliente.dto.ClienteDto;
import com.sharito.demo.micro_cliente.service.ClienteService;

@RestController
@RequestMapping("clientes")
public class ClienteController {

	private ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		super();
		this.clienteService = clienteService;
	}

	@PostMapping
	public ResponseEntity<ClienteDto> crear(@RequestBody ClienteDto clienteDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.crear(clienteDto));
	}

	@PutMapping("/{codigoCliente}")
	public ResponseEntity<ClienteDto> actualizar(@RequestBody ClienteDto clienteDto,
			@PathVariable String codigoCliente) {
		return ResponseEntity.ok((clienteService.actualizar(clienteDto, codigoCliente)));
	}

	@GetMapping("/consultarclientes")
	public ResponseEntity<List<ClienteDto>> consultarClientes() {
		return ResponseEntity.ok(clienteService.consultarClientes());
	}

	@GetMapping("/existe/{codigoCliente}")
	public ResponseEntity<Boolean> existsBycodigoCliente(@PathVariable String codigoCliente) {
		return ResponseEntity.ok(clienteService.existsBycodigoCliente(codigoCliente));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
		clienteService.eliminar(id);
		return ResponseEntity.noContent().build();

	}

}
