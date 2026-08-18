import com.cadastrointeligente.entity.Pessoa;

import java.util.HashSet;
import java.util.Set;

public class CadastroInteligente {
    public static void main(String[] args) {

        HashSet<Pessoa> pessoas = new HashSet<>();

        Pessoa pessoa1 = new Pessoa("Jonathan", 28);
        Pessoa pessoa2 = new Pessoa("Bruna", 32);
        Pessoa pessoa3 = new Pessoa("Jonathan", 28);
        Pessoa pessoa4 = new Pessoa("Rayene", 20);
        Pessoa pessoa5 = new Pessoa("Bruna", 32);

        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        pessoas.add(pessoa4);
        pessoas.add(pessoa5);

        System.out.println("Quantidade de pessoas no conjunto: " + pessoas.size());

        System.out.println("\nPessoas cadastradas:");

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        System.out.println("\nExplicação:");

        System.out.println(
                "As pessoas '" + pessoa3 + "' e '" + pessoa5 + "' possuem o mesmo nome e a mesma idade de outra pessoa, portanto, foram consideradas iguais e não foram cadastradas."
        );
    }
}
