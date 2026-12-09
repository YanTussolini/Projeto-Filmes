package catalogo;

import java.util.ArrayList;
import java.util.List;

    public class CatalogoFilmesList implements CatalogoFilmes {
        private List<Filme> filmes = new ArrayList<>();

        @Override
        public void adicionar(Filme filme) throws FilmeJaCadastradoException {
            if (filmes.contains(filme)) {
                throw new FilmeJaCadastradoException(
                        "Você já registrou este filme nesta data: " + filme.getTitulo());
            }
            filmes.add(filme);
        }

        @Override
        public List<Filme> buscarPorTitulo(String titulo) {
            List<Filme> encontrados = new ArrayList<>();
            for (Filme f : filmes) {
                if (f.getTitulo().equalsIgnoreCase(titulo)) {
                    encontrados.add(f);
                }
            }
            return encontrados;
        }

        @Override
        public List<Filme> listarTodos() {
            return new ArrayList<>(filmes);
        }

        @Override
        public boolean remover(Filme filme) {
            return filmes.remove(filme);
        }
    }
