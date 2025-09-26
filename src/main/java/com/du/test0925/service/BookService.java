package com.du.test0925.service;


import com.du.test0925.domain.Book;
import com.du.test0925.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;

    public List<Book> findAll() {
        return bookMapper.findAll();
    }

    public Book findById(long id) {
        return bookMapper.findById(id);
    }

    public void create(Book book) {
        bookMapper.insert(book);
    }

    public void update(Book book) {
        bookMapper.update(book);
    }

    public void delete(long id) {
        bookMapper.delete(id);
    }

    public List<Book> findPage(int offset, int limit) {
        return bookMapper.findPage(offset, limit);
    }

    public int count() {
        return bookMapper.count();
    }



}
