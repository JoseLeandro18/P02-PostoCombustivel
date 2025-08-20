package P02.PostoCombustivel.controller;

import P02.PostoCombustivel.infrastructure.entities.TipoDeCombustivel;
import P02.PostoCombustivel.service.TipoDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tipoDeCombustivel")
public class TipoDeCombustivelController {

    private final TipoDeCombustivelService tipoDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody TipoDeCombustivel tipoDeCombustivel) {
        tipoDeCombustivelService.criar(tipoDeCombustivel);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<TipoDeCombustivel>> buscarTiposDeCombustivel() {
        return ResponseEntity.ok(tipoDeCombustivelService.buscarTiposDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoDeCombustivel> buscarTiposDeCombustivelPorId(@PathVariable(name = "id") Integer id) {
        return ResponseEntity.ok(tipoDeCombustivelService.buscarTipoDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTipoDeCombustivelPorId(@PathVariable(name = "id") Integer id) {
        tipoDeCombustivelService.deletarTipoDeCombustivelPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> alterarTipoDeCombustivel(@RequestParam(name = "id") Integer id,
                                                                      @RequestBody TipoDeCombustivel tipoDeCombustivel) {
        tipoDeCombustivelService.alterarTipoDeCombustivel(id, tipoDeCombustivel);
        return ResponseEntity.ok().build();
    }
}
