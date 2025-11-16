package ai.supaths.spring6webapp.repositories;

import ai.supaths.spring6webapp.domain.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book,Long> {
}
