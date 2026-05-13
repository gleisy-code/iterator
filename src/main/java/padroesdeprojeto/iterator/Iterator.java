/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package padroesdeprojeto.iterator;

/**
 *
 * @author gleisy
 */
public class Iterator {

    public static void main(String[] args) {
        // cria a estrutura de dados(fila)Criar uma fila de atendimento.
        FilaAtendimento fila = new FilaAtendimento();
        
        // adiciona as senhas Adicionar pelo menos 5 senhas com dados diferentes.
        fila.adicionarSenha(new SenhaAtendimento("A001", "Maria", "prioritário"));
        fila.adicionarSenha(new SenhaAtendimento("A002", "João", "normal"));
        fila.adicionarSenha(new SenhaAtendimento("A003", "Carlos", "financeiro"));
        fila.adicionarSenha(new SenhaAtendimento("A004", "Ana", "agendamento"));
        fila.adicionarSenha(new SenhaAtendimento("A005", "Pedro", "suporte"));
        // Criar um Iterator a partir da fila.
        IteratorSenha iterator = fila.criarIterator();
        // Percorrer todas as senhas usando apenas o Iterator.
        while (iterator.temProximo()) {
            SenhaAtendimento senhaAtual = iterator.proximo();
            System.out.println("Chamando senha: " + senhaAtual);
        }
    }
}
