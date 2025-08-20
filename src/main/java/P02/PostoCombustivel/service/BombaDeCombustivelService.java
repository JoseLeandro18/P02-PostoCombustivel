package P02.PostoCombustivel.service;

import P02.PostoCombustivel.infrastructure.entities.BombaDeCombustivel;
import P02.PostoCombustivel.infrastructure.repository.BombaDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {
    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    // Metodo Criar e salvar no banco de dados.
    public void criar(BombaDeCombustivel bombaDeCombustivel) {
        bombaDeCombustivelRepository.save(bombaDeCombustivel);
    }

    // Metodo Buscar por ID.
    public BombaDeCombustivel buscarBombaDeCombustivelPorId(Integer idBomba) {
        return bombaDeCombustivelRepository.findById(idBomba).orElseThrow(() ->
                new NullPointerException("Bomba não encontrada no id: " + idBomba));
    }

    // Metodo Buscar todos.
    public List<BombaDeCombustivel> buscarBombasDeCombustivel() {
        return bombaDeCombustivelRepository.findAll();
    }

    // Metodo Deletar por ID.
    @Transactional
    public void deletarBombaDeCombustivelPorId(Integer idBomba) {
        bombaDeCombustivelRepository.deleteById(idBomba);
    }

    // Metodo de alterar por ID e Tipo.
    public void alterarBombaDeCombustivel(Integer idBomba, BombaDeCombustivel bombaDeCombustivel) {
        BombaDeCombustivel bomba = buscarBombaDeCombustivelPorId(idBomba);
        bombaDeCombustivel.setId(bomba.getId());
        bombaDeCombustivelRepository.save(bombaDeCombustivel);
    }


}
