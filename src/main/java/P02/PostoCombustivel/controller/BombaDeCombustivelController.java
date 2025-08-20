package P02.PostoCombustivel.controller;

import P02.PostoCombustivel.infrastructure.entities.BombaDeCombustivel;
import P02.PostoCombustivel.service.BombaDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bombaDeCombustivel")
public class BombaDeCombustivelController {

    private final BombaDeCombustivelService bombaDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody BombaDeCombustivel bombaDeCombustivel) {
        bombaDeCombustivelService.criar(bombaDeCombustivel);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<BombaDeCombustivel>> buscarBombaDeCombustivel() {
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombasDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombaDeCombustivel> buscarBombaDeCombustivelPorId(@PathVariable(name = "id") Integer id) {
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombaDeCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBombaCombustivel(@PathVariable(name = "id") Integer id) {
        bombaDeCombustivelService.deletarBombaDeCombustivelPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> alterarBombaDeCombustivel(@RequestParam(name = "id") Integer id,
                                                                        @RequestBody BombaDeCombustivel bombaDeCombustivel){
        bombaDeCombustivelService.alterarBombaDeCombustivel(id, bombaDeCombustivel);
        return ResponseEntity.ok().build();
    }
}
