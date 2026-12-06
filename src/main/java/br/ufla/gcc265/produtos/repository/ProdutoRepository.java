package br.ufla.gcc265.produtos.repository;

import br.ufla.gcc265.produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
