package com.example.my_repository.controllers;

import com.example.my_repository.models.Jogador;
import com.example.my_repository.services.JogadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jogadores")
public class JogadorController {
    private JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }


    @PostMapping
    public Jogador saveJogador(@RequestBody Jogador jogador) {
        return jogadorService.saveJogador(jogador.getNome(), jogador.getSobrenome());
    }

    @GetMapping
    public List<Jogador> getAllJogadores() {
        return jogadorService.getAllJogadores();
    }

    @GetMapping("/{idJogador}")
    public Jogador getJogadorById(@PathVariable UUID idJogador) {
        return jogadorService.findJogadorById(idJogador);
    }

    @GetMapping("/nome/{nome}")
    public List<Jogador> getJogadorByNome(@PathVariable String nome) {
        List<Jogador> jogadoresEncontrados = jogadorService.findJogadorByNome(nome);
        if (jogadoresEncontrados.isEmpty()) {
            throw new RuntimeException("Nenhum jogador encontrado");
        } else {
            return jogadoresEncontrados;
        }
    }

    @DeleteMapping("/{idJogador}")
    public String deleteJogador(@PathVariable UUID idJogador) {
        jogadorService.deleteJogador(idJogador);
        return "O jogador foi demitido com sucesso";
    }
}
