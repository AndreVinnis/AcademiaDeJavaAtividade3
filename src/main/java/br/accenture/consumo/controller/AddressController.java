package br.accenture.consumo.controller;

import br.accenture.consumo.domain.Address;
import br.accenture.consumo.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Autor: André Vinícius Barros Macambira
@RestController
@RequestMapping("/api/enderecos")
public class AddressController {

    @Autowired
    private AddressService service;

    @PostMapping("/{cep}")
    public ResponseEntity<Address> save(@PathVariable String cep) {
        Address novoEndereco = service.saveAddressByCep(cep);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEndereco);
    }

    @GetMapping
    public ResponseEntity<List<Address>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Address> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
