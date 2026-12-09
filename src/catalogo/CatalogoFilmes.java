package catalogo;

import java.util.List;

public interface CatalogoFilmes {
    void adicionar (Filme filme) throws FilmeJaCadastradoException;
    List<Filme> buscarPorTitulo(String titulo);
    List<Filme> listarTodos();
    boolean remover(Filme filme);
}
