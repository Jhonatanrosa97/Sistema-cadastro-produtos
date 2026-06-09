package com.exemplo.sistema_cadastro.controller;

import com.exemplo.sistema_cadastro.model.Produto;
import com.exemplo.sistema_cadastro.repository.ProdutoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

import java.util.List;
import java.util.Optional;

/**
 * Camada de controle (Controller) responsável por expor os endpoints da API REST
 * para operações com a entidade Produto.
 *
 * Todos os endpoints são mapeados pela rota base '/produtos'.
 */
@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    /**
     * Recupera a lista completa de todos os produtos cadastrados no banco de dados.
     *
     * @return Lista de produtos com status HTTP 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        List<Produto> produtos = produtoRepository.findAll();
        return ResponseEntity.ok(produtos);
    }

    /**
     * Busca um único produto pelo seu ID.
     *
     * @param id Identificador do produto (recebido na URL)
     * @return ResponseEntity com o Produto encontrado e status 200 (OK),
     *         ou status 404 (NOT FOUND) caso não exista
     */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Cria e persiste um novo produto no banco de dados.
     *
     * @param produto Objeto Produto recebido no corpo da requisição (JSON), validado com @Valid
     * @return Produto salvo com seu ID gerado, e status HTTP 201 (CREATED)
     */
    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        Produto produtoSalvo = produtoRepository.save(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    /**
     * Atualiza um produto existente no banco de dados.
     *
     * @param id Identificador do produto a ser atualizado (recebido na URL)
     * @param produtoAtualizado Objeto Produto com os dados atualizados (JSON), validado com @Valid
     * @return ResponseEntity com o Produto atualizado e status 200 (OK),
     *         ou status 404 (NOT FOUND) caso o ID não exista
     */
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto produtoAtualizado) {
        Optional<Produto> produtoExistente = produtoRepository.findById(id);

        if (produtoExistente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Produto produto = produtoExistente.get();
        produto.setNome(produtoAtualizado.getNome());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setDescricao(produtoAtualizado.getDescricao());

        Produto produtoSalvo = produtoRepository.save(produto);
        return ResponseEntity.ok(produtoSalvo);
    }

    /**
     * Remove um produto do banco de dados a partir do seu ID.
     *
     * @param id Identificador do produto a ser removido (recebido na URL)
     * @return ResponseEntity com status 204 (NO CONTENT) se a exclusão for bem-sucedida,
     *         ou status 404 (NOT FOUND) caso o produto não exista
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        produtoRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
