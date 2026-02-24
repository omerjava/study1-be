package book.study1.controller;


import book.study1.entity.Book;
import book.study1.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping ("/api/books")
public class BookController {

    @Autowired
    BookService bookService;

    private final String uploadDir = "uploads/";


    @GetMapping
    public List<Book> getAll() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return bookService.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Book create(@RequestBody Book book) {
        System.out.println(book);
        return bookService.save(book);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Book> addBookWithPhoto(@RequestPart("file") MultipartFile file,
                                                 @RequestPart("book") String bookJson) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        Book book = mapper.readValue(bookJson, Book.class);

        System.out.println("book in controller 1 : "+ book);

        // Save the file
        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filepath = Paths.get(uploadDir, filename);
        Files.createDirectories(filepath.getParent());
        Files.write(filepath, file.getBytes());

        // Save the URL/path in the Book entity
        book.setPhotoUrl("/" + uploadDir + filename);

        System.out.println("book2 "+ book);

        Book savedBook = bookService.save(book);
        return ResponseEntity.ok(savedBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
        return bookService.findById(id).map(existingBook -> {
                    existingBook.setName(book.getName());
                    existingBook.setAuthor(book.getAuthor());
                    existingBook.setDescription(book.getDescription());
                    return ResponseEntity.ok(bookService.save(existingBook));
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
