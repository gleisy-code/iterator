/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.iterator;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gleisy
 */

public class FilaAtendimento {
    private List<SenhaAtendimento> senhas = new ArrayList<>();

    public void adicionarSenha(SenhaAtendimento senha) {
        this.senhas.add(senha);
    }

    // A coleção é responsável por criar seu próprio Iterator
    public IteratorSenha criarIterator() {
        return new FilaAtendimentoIterator(this.senhas);
    }
}