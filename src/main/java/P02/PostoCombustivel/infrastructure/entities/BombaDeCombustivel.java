package P02.PostoCombustivel.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bomba_de_combustivel")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BombaDeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome_bomba_combustivel")
    private String nome;

    @ManyToOne
    @JoinColumn(name = "combustivel_id")
    private TipoDeCombustivel tipoDeCombustivel;

}
