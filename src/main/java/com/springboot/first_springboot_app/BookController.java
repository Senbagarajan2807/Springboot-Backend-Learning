package com.springboot.first_springboot_app;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;

@RestController
@RequestMapping("/bookApi")
public class BookController {

    @PostMapping(value = "/createBook",consumes = MediaType.APPLICATION_JSON_VALUE)
    public String createBook(@RequestBody BookData data){
       return "Data received: "+data.getBookName() + data.getBookId();
    }

    @PutMapping(value = "/updateBook/{bookId}")
    public ResponseEntity<BookData> updateBook(@PathVariable("bookId") int id, @RequestBody BookData updateData) {
        return ResponseEntity.ok(updateData);
    }


    @DeleteMapping(value = "/deleteBook/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable("bookId") int id) {
        return ResponseEntity.ok("BookData Deleted");
    }




}
