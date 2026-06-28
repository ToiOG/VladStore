package br.edu.ifsp.VladStore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class IndexController {

	@GetMapping("/")
	public String getIndex() {
		return "/";
	}
	
	@PostMapping("/")
	public String postIndex() {
		return "/";
	}
	
	@GetMapping("/telaInicial")
	public String getDashboard() {
		return "telaInicial";
	}
}
