package com.sharito.demo.micro_cliente.dto;

public class ClienteDto {

	private Integer id;
	private String codigoCliente;
	private String nombres;
	private String primerApellido;
	private String segundoApellido;

	public ClienteDto() {
		super();
	}

	public ClienteDto(Integer id, String codigoCliente, String nombres, String primerApellido, String segundoApellido) {
		super();
		this.id = id;
		this.codigoCliente = codigoCliente;
		this.nombres = nombres;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCodigoCliente() {
		return codigoCliente;
	}

	public void setCodigoCliente(String codigoCliente) {
		this.codigoCliente = codigoCliente;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return segundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		this.segundoApellido = segundoApellido;
	}

}
