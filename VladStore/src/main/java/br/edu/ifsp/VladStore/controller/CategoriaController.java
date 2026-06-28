package br.edu.ifsp.VladStore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsp.VladStore.model.Categoria;
import br.edu.ifsp.VladStore.service.CategoriaService;

@Controller
public class CategoriaController {

	@GetMapping("/cadCategoria")
	public String getCadCategoria() {
		return "cadCategoria";
	}
	

	@PostMapping("/cadCategoria")
	public String postCadCategoria() {
		return "cadCategoria";
	}
	
	@PostMapping("/cadastrarCategoria")
	public String PostCadastrarCategoria(Categoria categoria) {
		new CategoriaService().cadastrarCategoria(categoria);
		return "telaInicial";
	}
}
