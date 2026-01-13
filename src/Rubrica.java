import java.util.HashMap;

public class Rubrica {
    HashMap<String, Long> rubrica = new HashMap<>();
    private String nome;
    private long numero;

    public Rubrica(String nome, long numero) {
        this.nome = nome;
        this.numero = numero;
    }

    public void aggiungiContatto(String nome, long numero) {
        rubrica.put(nome, numero);
    }

    public void cancellaNome(String nome) {
        rubrica.remove(nome);
    }


    public void ricercaNomi(long numero) {


    }


}
