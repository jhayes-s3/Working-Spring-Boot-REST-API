package com.jms.mavendemo2.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.jms.mavendemo2.model.Book;
import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@RestController
public class BookShopController {
    @RequestMapping(method = GET, path = "/get_book")
    public String getBook(
            @RequestParam(value = "name", defaultValue = "a Book") String name_,
            @RequestParam(value = "age", defaultValue = "a Book") String age) {

        return "Test Book__" + name_ + "__AGE : " + age;
    }

    @RequestMapping(
            method = POST,
            consumes = "application/json",
            produces = "application/json",
            path = "/set_book")
    public String setBook(@RequestBody Book book) {
        return "Test Book__SET: " + book.getName();
    }
}
