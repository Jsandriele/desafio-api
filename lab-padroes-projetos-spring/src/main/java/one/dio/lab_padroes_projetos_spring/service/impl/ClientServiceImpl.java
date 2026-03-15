package one.dio.lab_padroes_projetos_spring.service.impl;

import one.dio.lab_padroes_projetos_spring.model.Client;
import one.dio.lab_padroes_projetos_spring.model.ClientRepository;
import one.dio.lab_padroes_projetos_spring.model.Endereco;
import one.dio.lab_padroes_projetos_spring.model.EnderecoRepository;
import one.dio.lab_padroes_projetos_spring.service.ClientService;
import one.dio.lab_padroes_projetos_spring.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private EnderecoRepository enderecoRepository;
    @Autowired
    private ViaCepService viaCepService;


    @Override
    public Iterable<Client> buscarTodos() {
        return clientRepository.findAll();
    }

    @Override
    public Client buscarPorId(Long id) {
       Optional<Client> client = clientRepository.findById(id);
        return client.get();
    }

    @Override
    public void inserir(Client client) {
        saveClient(client);

    }





    @Override
    public void atualizar(Long id, Client client) {
        Optional<Client> clientBd = clientRepository.findById(id);
        if(clientBd.isPresent()) {
            saveClient(client);
        }

    }




    @Override
    public void deletar(Long client) {
        clientRepository.deleteById(client);

    }
    private void saveClient(Client client) {
        String cep = client.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(Long.valueOf(cep)).orElseGet(()->{
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return null;
        });
        client.setEndereco(endereco);

        clientRepository.save(client);
    }
}
