package br.edu.ifsp.VladStore.service;

import org.springframework.beans.factory.annotation.Autowired;
import br.edu.ifsp.VladStore.model.Categoria;
import br.edu.ifsp.VladStore.repository.CategoriaRepository;

public class CategoriaService {
	
	@Autowired
	CategoriaRepository categoriaRepository;
	
	public void cadastrarCategoria(Categoria categoria) {
		
	
		Categoria cat = categoriaRepository.findByNomeIgnoreCase(categoria.getNome());
		
		
		
		System.out.println("chegou aqui");
		if(cat==null) {
			categoriaRepository.save(categoria);
		} else {
			System.out.println("Já existe...");
		}
	}
}