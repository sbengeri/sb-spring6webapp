package ai.supaths.spring6webapp.services;

import ai.supaths.spring6webapp.domain.Author;

public interface AuthorService {
    public Iterable<Author> findAll();
}
