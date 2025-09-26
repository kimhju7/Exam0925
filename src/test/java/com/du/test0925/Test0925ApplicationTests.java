package com.du.test0925;

import com.du.test0925.domain.Book;
import com.du.test0925.mapper.BookMapper;
import org.apache.ibatis.annotations.Options;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//@MybatisTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//이거 위에 애들 쓰면 insert했는데도 select All 할때 안나온다 주의!!!!!
@SpringBootTest
class Test0925ApplicationTests {

    @Autowired
    private BookMapper bookMapper;


    @Test
    void contextLoads_findById() {
        Book book = bookMapper.findById(1L);
        System.out.println(book);
    }

    @Test
    void contextLoads_findAll() {
        List<Book> books = bookMapper.findAll();
        System.out.println(books);
    }

    @Test
    void contextLoads() {
        Book book = new Book();
        book.setTitle("테스트12");
        book.setBookname("테스트책");
        book.setContent("재밌다");
        book.setWriter("김자바");
        book.setReview(3);

        bookMapper.insert(book);
        System.out.println(book);

    }


}
