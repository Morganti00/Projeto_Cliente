package com.projetojpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetojpa.entity.Cliente;
import com.projetojpa.service.ClienteService;

@RestController
@RequestMapping("/produto")
public class ClienteController {

	private final ClienteService produtoService;

	// Link produtoService
	public ClienteController(ClienteService produtoService) {
		this.produtoService = produtoService;
	}

	// Post
	@PostMapping
	public Cliente InserirProduto(@RequestBody Cliente produto) {
		return produtoService.salvarProduto(produto);
	}

	// GetById
	@GetMapping("/{id}")
	public Cliente BuscaProduto(@PathVariable long id) {
		return produtoService.getProdutoPorId(id);
	}

	// Get
	@GetMapping
	public List<Cliente> ListaTodosProdutos() {
		return produtoService.getAllProdutos();
	}

	// Delete
	@DeleteMapping("/{id}")
	public void DeletarProduto(@PathVariable long id) {
		produtoService.excluirProduto(id);
	}
}
