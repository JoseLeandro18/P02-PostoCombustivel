package P02.PostoCombustivel.infrastructure.repository;

import P02.PostoCombustivel.infrastructure.entities.BombaDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombaDeCombustivelRepository extends JpaRepository<BombaDeCombustivel, Integer> {
}
