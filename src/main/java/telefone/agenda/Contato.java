package telefone.agenda;

public class Contato {
    private int id;
    private String nome;
    private String telefone;
    private boolean favorito;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }
    public String getTelefoneFormatado() {

        String numero = telefone.replaceAll("\\D", "");

        if (numero.length() == 11) {
            return numero.replaceFirst(
                    "(\\d{2})(\\d{5})(\\d{4})",
                    "($1) $2-$3"
            );
        }

        if (numero.length() == 10) {
            return numero.replaceFirst(
                    "(\\d{2})(\\d{4})(\\d{4})",
                    "($1) $2-$3"
            );
        }

        return telefone;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }
}
