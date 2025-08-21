package io.github.manoelcampos.vendas.api.feature.cidade;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.*;

/** IT = Integration Test = Teste de integração.
 * Testes de integração verificam o funcionamento da aplicação por completo.
 * Neste caso, o teste vai de fato iniciar a aplicação para poder testar o controller.
 */

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CidadeControllerIT {
    // @Autowired injeta (criar automaticamente)
    // Uma instância de um objeto.
    // O Client é um cliente HTTP.
    // O WebTestClientt é usado para fazer requisições HTTP. Ele implementa uma API fluente, onde podemos encadear as chamadas de metodo.
    @Autowired
    private WebTestClient client;

    @Test
    void findById() {
        findById(1);
    }

    private void findById(int id) {
        var cidadeEsperada = new Cidade(1);
        client.get()
                .uri("/cidade/{id}", id)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Cidade.class)
                .isEqualTo(cidadeEsperada);
    }

    @Test
    void findByIdInexistente() {
        findByIdInexistente(9999);
    }

    @Test
    void deleteById() {
        int id = 10;
        client.delete()
                .uri("/cidade/{id}", id)
                .exchange() // envia a requisição
                .expectStatus().isNoContent();

        findByIdInexistente(id);
    }

    @Test
    void deleteByIdNaoExclui() {
        int id = 1;
        client.delete()
                .uri("/cidade/{id}", id)
                .exchange() // envia a requisição
                .expectStatus().isEqualTo(409);
        findById(id);
    }

    private void findByIdInexistente(int idInexistente) {
        client.get()
                .uri("/cidade/{id}", idInexistente)
                .exchange() // envia a requisição
                .expectStatus().isNotFound();
    }
}