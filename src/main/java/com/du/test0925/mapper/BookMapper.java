package com.du.test0925.mapper;


import com.du.test0925.domain.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper {
    @Select("select * from book order by id desc")
    List<Book> findAll();

    @Select("SELECT * FROM book WHERE id = #{id}")
    Book findById(Long id);

    @Insert("insert into book(title, bookname, content, writer,review) values (#{title}, #{bookname}, #{content}, #{writer}, #{review})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Book book);

    @Update("update book set title = #{title}, bookname = #{bookname}, " +
            "content = #{content}, writer = #{writer}, review = #{review} where id = #{id}")
    void update(Book book);

    @Delete("delete from book where id = #{id}")
    void delete(Long id);

    @Select("SELECT * FROM book ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}")
    List<Book> findPage(@Param("offset") int offset, @Param("limit") int limit);

    @Select("select count(*) from book")
    int count();

}
