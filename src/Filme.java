public class Filme {
    private String titulo;
    private String genero;
    private int classificacaoIndicativa;
    private String plano;

    public String exibirInformacaoesFilme(){
        return "Dados do filme\nTítulo: " + titulo + "\nGênero: " + genero + "\nClassificação: "
                + classificacaoIndicativa + "\nPlano do filme: " + plano;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(int classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public String getPlano() {
        return plano;
    }

    public void setPlano(String plano) {
        this.plano = plano;
    }
}
