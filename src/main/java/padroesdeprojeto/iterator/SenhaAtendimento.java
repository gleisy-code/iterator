/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.iterator;

/**
 *
 * @author gleisy
 */
public class SenhaAtendimento {
    private String codigo;
    private String nome;
    private String tipo;

    public SenhaAtendimento(String codigo, String nome, String tipo) {
        this.codigo = codigo;
        this.nome = nome;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome +  "-"+tipo ;
    }
}