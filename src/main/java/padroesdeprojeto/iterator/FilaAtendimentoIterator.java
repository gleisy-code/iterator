/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.iterator;

/**
 *
 * @author gleisy
 */
import java.util.List;

public class FilaAtendimentoIterator implements IteratorSenha {
    private List<SenhaAtendimento> lista;
    private int posicao = 0;

    public FilaAtendimentoIterator(List<SenhaAtendimento> lista) {
        this.lista = lista;
    }

    @Override
    public boolean temProximo() {
        return posicao < lista.size();
    }

    @Override
    public SenhaAtendimento proximo() {
        if (temProximo()) {
            return lista.get(posicao++);
        }
        return null;
    }
}
