package cristian.sprint.projeto.repository;

import cristian.sprint.projeto.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro,Long> {

}
