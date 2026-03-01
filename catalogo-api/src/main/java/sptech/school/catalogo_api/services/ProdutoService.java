package sptech.school.catalogo_api.services;

import org.springframework.stereotype.Service;
import sptech.school.catalogo_api.models.Produto;
import sptech.school.catalogo_api.repository.ProdutoRepository;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // Cadastrar novo produto
    public void cadastrarProduto(Produto produto) {
        // Validação simples
        if (produto.getNome() == null || produto.getNome().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (produto.getPreco() == null || produto.getPreco() < 0) {
            throw new IllegalArgumentException("O preço do produto deve ser positivo.");
        }

        produtoRepository.inserir(produto);
    }

    // Listar todos os produtos
    public List<Produto> listarTodosProdutos() {
        return produtoRepository.listarTodos();
    }

    // Buscar produto por ID
    public Produto buscarProdutoPorId(Integer id) {
        Produto produto = produtoRepository.buscarPorId(id);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado para o ID: " + id);
        }
        return produto;
    }

    // Atualizar produto existente
    public void atualizarProduto(Integer id, Produto produtoAtualizado) {
        Produto produtoExistente = produtoRepository.buscarPorId(id);
        if (produtoExistente == null) {
            throw new IllegalArgumentException("Produto não encontrado para o ID: " + id);
        }

        // Atualiza os dados
        produtoExistente.setNome(produtoAtualizado.getNome());
        produtoExistente.setPreco(produtoAtualizado.getPreco());

        produtoRepository.atualizar(produtoExistente);
    }

    // Remover produto
    public void removerProduto(Integer id) {
        Produto produtoExistente = produtoRepository.buscarPorId(id);
        if (produtoExistente == null) {
            throw new IllegalArgumentException("Produto não encontrado para o ID: " + id);
        }

        produtoRepository.remover(id);
    }
}