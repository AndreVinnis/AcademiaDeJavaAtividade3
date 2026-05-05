package br.accenture.consumo.repository;

import br.accenture.consumo.domain.Address;
import org.springframework.data.jpa.repository.JpaRepository;

// Autor: André Vinícius Barros Macambira
public interface AddressRepository extends JpaRepository<Address, Long> {
}
