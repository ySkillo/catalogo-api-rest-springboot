package sptech.school.catalogo_api.controllers;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sptech.school.catalogo_api.dtos.ProdutoRequestDTO;
import sptech.school.catalogo_api.dtos.ProdutoResponseDTO;
import sptech.school.catalogo_api.models.Produto;
import sptech.school.catalogo_api.services.ProdutoService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Cadastrar novo produto
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> cadastrarProduto(@RequestBody ProdutoRequestDTO produtoDTO) {
        Produto produto = new Produto(produtoDTO.getNome(), produtoDTO.getPreco());
        produtoService.cadastrarProduto(produto);
        ProdutoResponseDTO responseDTO = new ProdutoResponseDTO(produto.getId(), produto.getNome(), produto.getPreco());
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // Listar todos os produtos
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodosProdutos() {
        List<ProdutoResponseDTO> produtos = produtoService.listarTodosProdutos()
                .stream()
                .map(p -> new ProdutoResponseDTO(p.getId(), p.getNome(), p.getPreco()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(produtos);
    }

    // Buscar produto por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarProdutoPorId(@PathVariable Integer id) {
        try {
            Produto p = produtoService.buscarProdutoPorId(id);
            ProdutoResponseDTO responseDTO = new ProdutoResponseDTO(p.getId(), p.getNome(), p.getPreco());
            return ResponseEntity.ok(responseDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Atualizar produto existente
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizarProduto(@PathVariable Integer id,
                                                               @RequestBody ProdutoRequestDTO produtoDTO) {
        try {
            Produto produtoAtualizado = new Produto(produtoDTO.getNome(), produtoDTO.getPreco());
            produtoService.atualizarProduto(id, produtoAtualizado);

            Produto p = produtoService.buscarProdutoPorId(id);
            ProdutoResponseDTO responseDTO = new ProdutoResponseDTO(p.getId(), p.getNome(), p.getPreco());
            return ResponseEntity.ok(responseDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Remover produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerProduto(@PathVariable Integer id) {
        try {
            produtoService.removerProduto(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}