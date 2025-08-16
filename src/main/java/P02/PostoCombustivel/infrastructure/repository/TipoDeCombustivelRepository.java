package P02.PostoCombustivel.infrastructure.repository;

import P02.PostoCombustivel.infrastructure.entities.TipoDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDeCombustivelRepository extends JpaRepository<TipoDeCombustivel, Integer> {
}
