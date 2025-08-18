package P02.PostoCombustivel.service;

import P02.PostoCombustivel.infrastructure.entities.Abastecimento;
import P02.PostoCombustivel.infrastructure.entities.BombaDeCombustivel;
import P02.PostoCombustivel.infrastructure.repository.AbastecimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {
    private final AbastecimentoRepository abastecimentoRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;

    public void abastecer(Integer idBomba, Long quantidadeLitros) {
        BombaDeCombustivel bomba = bombaDeCombustivelService.buscarBombaDeCombustivelPorId(idBomba);

        BigDecimal valorTotal = bomba.getTipoDeCombustivel().getPrecoPorLitro()
                .multiply(BigDecimal.valueOf(quantidadeLitros));

        Abastecimento abastecimento = Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombaDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(quantidadeLitros)
                .build();
        abastecimentoRepository.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimento() {
        return abastecimentoRepository.findAll();
    }
}
