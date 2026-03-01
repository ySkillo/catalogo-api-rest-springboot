package sptech.school.catalogo_api.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import sptech.school.catalogo_api.models.Produto;
import java.util.List;

@Repository
public class ProdutoRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProdutoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper para transformar o ResultSet em Produto
    private final RowMapper<Produto> produtoRowMapper = (rs, rowNum) ->
            new Produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getDouble("preco")
            );

    //Cadastrar novo produto
    public void inserir(Produto produto) {
        String sql = "INSERT INTO produto (nome, preco) VALUES (?, ?)";
        jdbcTemplate.update(sql, produto.getNome(), produto.getPreco());
    }

    //Listar todos os produtos
    public List<Produto> listarTodos() {
        String sql = "SELECT * FROM produto";
        return jdbcTemplate.query(sql, produtoRowMapper);
    }

    //Buscar produto por ID
    public Produto buscarPorId(Integer id) {
        String sql = "SELECT * FROM produto WHERE id = ?";
        List<Produto> resultados = jdbcTemplate.query(sql, produtoRowMapper, id);
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    //Atualizar produto existente
    public void atualizar(Produto produto) {
        String sql = "UPDATE produto SET nome = ?, preco = ? WHERE id = ?";
        jdbcTemplate.update(sql, produto.getNome(), produto.getPreco(), produto.getId());
    }

    //Remover produto do catálogo
    public void remover(Integer id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}