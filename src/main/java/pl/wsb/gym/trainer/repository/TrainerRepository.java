package pl.wsb.gym.trainer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gym.trainer.entity.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
