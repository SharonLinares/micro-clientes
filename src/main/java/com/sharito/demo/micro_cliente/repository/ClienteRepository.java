package com.sharito.demo.micro_cliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sharito.demo.micro_cliente.entity.ClienteEntity;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

	boolean existsBycodigoCliente(String codigoCliente);

	ClienteEntity findByCodigoCliente(String codigoCliente);

}
