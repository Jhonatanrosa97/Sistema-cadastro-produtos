package com.exemplo.sistema_cadastro.repository;

import com.exemplo.sistema_cadastro.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Camada de acesso ao banco de dados (Repository) para a entidade Produto.
 *
 * Ao estender {@link JpaRepository}, esta interface herda automaticamente
 * um conjunto robusto de métodos prontos para operações de CRUD e consultas
 * paginadas, sem a necessidade de escrever uma única linha de SQL ou JPQL.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Não é necessário implementar nada aqui!
    // O Spring Data JPA já fornece, de forma automática, métodos como:
    //  - save(Produto produto)        -> INSERT/UPDATE
    //  - findById(Long id)            -> SELECT WHERE id = ?
    //  - findAll()                    -> SELECT * FROM produto
    //  - deleteById(Long id)          -> DELETE WHERE id = ?
    //  - count()                      -> SELECT COUNT(*) FROM produto
    //  - existsById(Long id)          -> SELECT 1 FROM produto WHERE id = ?
    //  - findAll(Pageable pageable)   -> SELECT com paginação
    //
    // Caso precise de consultas customizadas, basta declarar a assinatura
    // do método seguindo a convenção de nomenclatura do Spring (ex.: findByNome)
    // e a implementação JPQL será gerada automaticamente.
}
