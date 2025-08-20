package P02.PostoCombustivel.service;

import P02.PostoCombustivel.infrastructure.entities.TipoDeCombustivel;
import P02.PostoCombustivel.infrastructure.repository.TipoDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoDeCombustivelService {

    private final TipoDeCombustivelRepository tipoDeCombustivelRepository;

    // Metodo Criar e salvar no banco de dados.
    public void criar(TipoDeCombustivel tipoDeCombustivel) {
        tipoDeCombustivelRepository.save(tipoDeCombustivel);
    }

    // Metodo Buscar por ID.
    public TipoDeCombustivel buscarTipoDeCombustivelPorId(Integer id) {
        return tipoDeCombustivelRepository.findById(id).orElseThrow(() ->
                new NullPointerException("Tipo de combustivel não encontrada pelo id: " + id));
    }

    // Metodo Buscar todos.
    public List<TipoDeCombustivel> buscarTiposDeCombustivel() {
        return tipoDeCombustivelRepository.findAll();
    }

    // Metodo Deletar por ID.
    @Transactional
    public void deletarTipoDeCombustivelPorId(Integer id) {
        tipoDeCombustivelRepository.deleteById(id);
    }

    // Metodo de alterar por ID e Tipo.
    public void alterarTipoDeCombustivel(Integer id, TipoDeCombustivel tipoDeCombustivel) {
        TipoDeCombustivel tipo = buscarTipoDeCombustivelPorId(id);
        tipoDeCombustivel.setId(tipo.getId());
        tipoDeCombustivelRepository.save(tipoDeCombustivel);
    }


}
