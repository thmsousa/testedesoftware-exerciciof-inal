package io.github.manoelcampos.vendas.api.feature.cidade;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
Slice Test: testa apenas una determinada camada da aplicação (slice = pedaço). Neste caso, um controller.
 Ele não inicia a aplicação (não usa uma porta HTTP), fazendo o teste ser bem mais rápido.
 e consumir menos memória.
 */
@WebMvcTest(CidadeController.class)
class CidadeControllerTest {

    /**
     * O MockMvcTester é usado para simular requisições HTTP para os metódos do ccontroller.
     * Mock pode traduzir como "simular".
     * Mock literalmente significa "zombar".
     * É zombar pq a classe MockMvcTester vai fingir que ta enviando requisições HTTP.
     * tambem tem API fluente como o WebTestClient.
     * Este mock "client" é o spring que irácontrolar. O mock criado com @MockitoBean é voce quem controla.
     */
    @Autowired
    private MockMvcTester client;

    /** @Autowired pede pro spring instanciar o objeto, mas não dá pra usar aqui pois não vai existir
     * uma conexão com o banco. Se não tem como repositorio funcionar e nao tem como o serviço funcionar
     * tambem, pois ele depende do repositorio.
     */

    // @Autowired private CidadeRepository repository;
    // @Autowired private CidadeService service;

    /**
     * Mock tambem significa "objeto fake" (falso).
     * Neste casso, estamos criando um service falso, que finge que é um service real.
     * Ele é falso pois tambem vai fingir que acessa o banco, mas não acessa pois no Slice Test
     * não existe conexão com o banco.
     * O mock apenas finge que esta fazendo as coisas. é como uma pessoa que te dá uma cedula de dinheiro falso.
     * Um objeto mock é um fantoche.
     * voce quem controla o funcionamento dele.
     * O dev é o ventriloquo que controla o fantoche.
     * Usamos o @MockitoBean para criar um mock (fantoche) do serviço.
     * Mockito pe uma das bibliotecas usadas pelo spring-test.
     * https://site.mockito.org
     * @MockitoBean é a anontação que substitui @Mockbean
     * Esta anitação tambem injeta o serviço no controller. Ou seja, ao instanciar o controller, ele passsa
     * a instancia do service para ele.
     */
    @MockitoBean
    private CidadeService service;

    @Test
    void findByIdValido() {
        final long id = 1;
        final var cidadeEsperada = new Cidade(1);
        Mockito
                .when(service.findById(id))
                .thenReturn(Optional.of(cidadeEsperada));

        client.get()
                .uri("/cidade/{id}", id) // URI é a mesma coisa que o URL, ou seja endereço
                .exchange() // envia a requisição
                .assertThat()
                .hasStatusOk()
                .bodyJson() // adicional
                .convertTo(Cidade.class)
                .isEqualTo(cidadeEsperada);
    }

    @Test
    void delete() {
        final long id = 1;
        final var cidadeEsperada = new Cidade(1);
        // when(service.deleteById(Mockito.anyInt())).thenReturn(true);
        Mockito
                .when(service.deleteById(id))
                .thenReturn(true);

        client.delete()
                .uri("/cidade/{id}", id) // URI é a mesma coisa que o URL, ou seja endereço
                .exchange() // envia a requisição
                .assertThat()
                .hasStatus(HttpStatus.NO_CONTENT);
    }

    @Test
    void findByIdInValido() {
        final long idInvalido = 0;

        client.get()
                .uri("/cidade/{idInvalido}", idInvalido) // URI é a mesma coisa que o URL, ou seja endereço
                .exchange() // envia a requisição
                .assertThat()
                .hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deleteById() {
        final long idInvalido = 0;
        client.delete()
                .uri("/cidade/{idInvalido}", idInvalido) // URI é a mesma coisa que o URL, ou seja endereço
                .exchange() // envia a requisição
                .assertThat()
                .hasStatus(HttpStatus.BAD_REQUEST);
    }

}