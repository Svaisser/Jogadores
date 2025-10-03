package com.example.my_repository.services;

import com.example.my_repository.models.Jogador;
import com.example.my_repository.repositories.JogadorRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class JogadorService {
    private JogadorRepository jogadorRepository;

    public JogadorService(JogadorRepository jogadorRepository){
        this.jogadorRepository = jogadorRepository;
    }

    public Jogador saveJogador(String nome, String sobrenome) {
        Jogador newJogador = new Jogador();
        newJogador.setNome(nome);
        newJogador.setSobrenome(sobrenome);
        newJogador.setClube("Criciúma");
        jogadorRepository.save(newJogador);
        return  newJogador;
    }

    public List<Jogador> getAllJogadores() {
        return jogadorRepository.findAll();
    }

    public Jogador findJogadorById(UUID idJogador) {
        return jogadorRepository.findById(idJogador)
                .orElseThrow(() -> new RuntimeException("Jogador não encontrado"));
    }

    public List<Jogador> findJogadorByNome(String nome) {
        Jogador probe = new Jogador();
        probe.setNome(nome);

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        Example<Jogador> example = Example.of(probe, matcher);

        return jogadorRepository.findBy(example, query -> query.all());
    }



    public void deleteJogador(UUID idJogador) {
        jogadorRepository.deleteById(idJogador);
    }

}
