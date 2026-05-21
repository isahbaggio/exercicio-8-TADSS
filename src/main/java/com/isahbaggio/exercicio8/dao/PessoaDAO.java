package com.isahbaggio.exercicio8.dao;

import com.isahbaggio.exercicio8.model.Pessoa;
import redis.clients.jedis.Jedis;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class PessoaDAO {

    private final Jedis redis;

    public PessoaDAO() {
        this.redis = new Jedis("localhost", 6379);
    }

    private String gerarChave(String apelido) {
        return "contatos:" + apelido;
    }

    private byte[] serializar(Pessoa pessoa) {

        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream output = new ObjectOutputStream(baos);

            output.writeObject(pessoa);
            output.flush();

            return baos.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Erro ao serializar pessoa.");
        }
    }

    private Pessoa desserializar(byte[] dados) {

        try {
            ByteArrayInputStream bais = new ByteArrayInputStream(dados);
            ObjectInputStream input = new ObjectInputStream(bais);

            return (Pessoa) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erro ao desserializar pessoa.");
        }
    }

    // CREATE
    public void salvar(Pessoa pessoa) {

        String chave = gerarChave(pessoa.getApelido());

        redis.set(
                chave.getBytes(),
                serializar(pessoa)
        );
    }

    // READ
    public Pessoa buscar(String apelido) {

        String chave = gerarChave(apelido);

        byte[] dados = redis.get(chave.getBytes());

        if (dados == null) {
            return null;
        }

        return desserializar(dados);
    }

    // UPDATE
    public void atualizar(Pessoa pessoa) {

        String chave = gerarChave(pessoa.getApelido());

        if (redis.exists(chave)) {

            redis.set(
                    chave.getBytes(),
                    serializar(pessoa)
            );
        }
    }

    // DELETE
    public void deletar(String apelido) {

        String chave = gerarChave(apelido);

        redis.del(chave);
    }

    public void encerrar() {
        redis.close();
    }
}