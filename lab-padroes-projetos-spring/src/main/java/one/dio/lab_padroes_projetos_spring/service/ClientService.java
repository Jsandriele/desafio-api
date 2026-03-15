package one.dio.lab_padroes_projetos_spring.service;

import one.dio.lab_padroes_projetos_spring.model.Client;

public interface ClientService {
    Iterable<Client> buscarTodos();
    Client buscarPorId(Long id);

    void inserir(Client client);
    void atualizar(Long id,Client client);

    void deletar(Long client);


}
