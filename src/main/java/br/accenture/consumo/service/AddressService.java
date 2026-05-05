package br.accenture.consumo.service;

import br.accenture.consumo.client.ViaCepClient;
import br.accenture.consumo.domain.Address;
import br.accenture.consumo.dto.ViaCepResponseDTO;
import br.accenture.consumo.exceptions.CepNotFoundException;
import br.accenture.consumo.exceptions.CommunicationExternalApiError;
import br.accenture.consumo.exceptions.AddressNotFoundException;
import br.accenture.consumo.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Autor: André Vinícius Barros Macambira
@Service
public class AddressService {

    @Autowired
    private AddressRepository repository;

    @Autowired
    private ViaCepClient viaCepClient;

    public Address saveAddressByCep(String cep) {
        ViaCepResponseDTO response = viaCepClient.fetchAddressByCep(cep);

        if(response == null){
            throw new CommunicationExternalApiError("Falha na comunicação com a API externa.");
        }
        if(response.erro() != null && response.erro()){
            throw new CepNotFoundException("O CEP " + cep + " não foi encontrado na base do ViaCEP.");
        }
        if (response.cep() == null) {
            throw new CommunicationExternalApiError("Resposta inválida recebida do ViaCEP.");
        }

        Address address = new Address(response);
        return repository.save(address);
    }

    public List<Address> findAll(){
        return repository.findAll();
    }

    public Address findById(Long id){
        return repository.findById(id).orElseThrow(() -> new AddressNotFoundException("Nenhum endereço encontrado"));
    }

    public void delete(Long id){
        Address address = findById(id);
        repository.delete(address);
    }
}
