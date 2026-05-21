package com.isahbaggio.exercicio8;

import com.isahbaggio.exercicio8.dao.PessoaDAO;
import com.isahbaggio.exercicio8.model.Pessoa;

public class Main {

    public static void main(String[] args) {

        PessoaDAO dao = new PessoaDAO();

        Pessoa pessoa = new Pessoa(
                1L,
                "isa",
                "Isabel Baggio",
                "47999999999",
                "isa@email.com"
        );

        // CREATE
        dao.salvar(pessoa);
        System.out.println("Pessoa cadastrada!");

        // READ
        Pessoa consulta = dao.buscar("isa");
        System.out.println(consulta);

        // UPDATE
        pessoa.setTelefone("47988888888");
        dao.atualizar(pessoa);

        System.out.println("Pessoa atualizada:");
        System.out.println(dao.buscar("isa"));

        // DELETE
        dao.deletar("isa");

        System.out.println("Pessoa removida!");

        dao.encerrar();
    }
}