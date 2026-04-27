import br.com.alura.idadepessoa.IdadePessoa;

public class Main {
    public static void main(String[] args) {
        IdadePessoa pessoa = new IdadePessoa();
        pessoa.setIdade(30);
        pessoa.setNome("André");

        pessoa.verificaIdade();
    }
}
