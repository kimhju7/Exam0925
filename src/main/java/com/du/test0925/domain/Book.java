package com.du.test0925.domain;


import lombok.Data;

@Data
public class Book {
    private Long id;
    private String title;
    private String bookname;
    private String content;
    private String writer;
    private double review;
}
