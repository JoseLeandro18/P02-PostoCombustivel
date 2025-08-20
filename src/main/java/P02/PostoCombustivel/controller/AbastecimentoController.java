package P02.PostoCombustivel.controller;

import P02.PostoCombustivel.infrastructure.entities.Abastecimento;
import P02.PostoCombustivel.service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/abastecimento")
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestParam(name = "idBomba") Integer idBomba,
                                      @RequestParam(name = "quantidadeLitros") Long quantidadeLitros) {
        abastecimentoService.abastecer(idBomba, quantidadeLitros);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> buscarAbastecimentos() {
        return ResponseEntity.ok(abastecimentoService.buscarAbastecimento());
    }
}
