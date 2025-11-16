package ai.supaths.spring6webapp.bootstrap;


import ai.supaths.spring6webapp.domain.Author;
import ai.supaths.spring6webapp.domain.Book;
import ai.supaths.spring6webapp.domain.Publisher;
import ai.supaths.spring6webapp.repositories.AuthorRepository;
import ai.supaths.spring6webapp.repositories.BookRepository;
import ai.supaths.spring6webapp.repositories.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Author ssb = new Author();
        ssb.setFirstName("Sudhin");
        ssb.setLastName("Bengeri");

        Book ssbBook = new Book();
        ssbBook.setIsbn("123456789");
        ssbBook.setTitle("AI Revolution 2025");

        Author ssbSaved = authorRepository.save(ssb);
        Book ssbBookSaved = bookRepository.save(ssbBook);

        Author auth1 = new Author();
        auth1.setFirstName("Shawn");
        auth1.setLastName("Achor");

        Book book1 = new Book();
        book1.setIsbn("123456798");
        book1.setTitle("The Happiness Advantage");

        Author auth1Saved = authorRepository.save(auth1);
        Book book1Saved = bookRepository.save(book1);

        Publisher pub1 = new Publisher();
        pub1.setName("CurrencyBooks");
        Publisher pub2 = new Publisher();
        pub2.setName("O'Reilly");

        Publisher pub1S = publisherRepository.save(pub1);
        Publisher pub2S = publisherRepository.save(pub2);

        ssbSaved.getBooks().add(ssbBookSaved);
        ssbBookSaved.getAuthors().add(ssbSaved);
        auth1Saved.getBooks().add(book1Saved);
        book1Saved.getAuthors().add(auth1Saved);

        ssbBookSaved.setPublisher(pub2S);
        book1Saved.setPublisher(pub1S);

        authorRepository.save(ssbSaved);
        authorRepository.save(auth1Saved);
        bookRepository.save(ssbBookSaved);
        bookRepository.save(book1Saved);

        System.out.println("In bootstrap data");
        System.out.println("Author count:" +  authorRepository.count());
        System.out.println("Book count:" +  bookRepository.count());
        System.out.println("Publisher count:" +  publisherRepository.count());
    }
}
