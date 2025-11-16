package ai.supaths.spring6webapp.repositories;

import ai.supaths.spring6webapp.domain.Author;
import org.springframework.data.repository.CrudRepository;

public interface AuthorRepository extends CrudRepository<Author,Long> {
}
