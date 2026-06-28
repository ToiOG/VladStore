package br.edu.ifsp.VladStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifsp.VladStore.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
//<retorno> findBy<nomeDoAtributo>(<atributo>)
	
	Categoria findByNomeIgnoreCase(String nome);
}
