package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Cliente;
import com.projetojpa.repository.ClienteRepository;


@Service
public class ClienteService {

	private final ClienteRepository produtoRepository;
	
	
	@Autowired
	public ClienteService (ClienteRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	public Cliente salvarProduto(Cliente produto) {
		return produtoRepository.save(produto);
	}
	public void excluirProduto(Long id) {
		produtoRepository.deleteById(id);
	}
	public List<Cliente> getAllProdutos() {
		return produtoRepository.findAll();
	}
	public Cliente getProdutoPorId(Long id) {
		return produtoRepository.findById(id).orElse(null);
	}

}
