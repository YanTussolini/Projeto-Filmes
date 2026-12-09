package catalogo;

import java.time.LocalDate;
import java.util.Objects;

public class Filme {
    private String titulo;
    private LocalDate dataAssistido;
    private double nota;
    private boolean reassistido;

    public Filme() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getDataAssistido() {
        return dataAssistido;
    }

    public void setDataAssistido(LocalDate dataAssistido) {
        this.dataAssistido = dataAssistido;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public boolean isReassistido() {
        return reassistido;
    }

    public void setReassistido(boolean reassistido) {
        this.reassistido = reassistido;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "titulo:'" + titulo + '\'' +
                ", dataAssistido:" + dataAssistido +
                ", nota:" + nota +
                ", reassistido:" + reassistido +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Filme filme = (Filme) o;
        return Objects.equals(titulo, filme.titulo) && Objects.equals(dataAssistido, filme.dataAssistido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, dataAssistido);
    }

    public Filme(String titulo, LocalDate dataAssistido, double nota, boolean reassistido) {
        this.titulo = titulo;
        this.dataAssistido = dataAssistido;
        this.nota = nota;
        this.reassistido = reassistido;
    }
}
