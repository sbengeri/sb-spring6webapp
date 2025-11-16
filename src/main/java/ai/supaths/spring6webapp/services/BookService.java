package ai.supaths.spring6webapp.services;

import ai.supaths.spring6webapp.domain.Book;

public interface BookService {
    Iterable<Book> findAll();
}
