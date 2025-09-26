package com.du.test0925.controller;

import com.du.test0925.domain.Book;
import com.du.test0925.mapper.BookMapper;
import com.du.test0925.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookMapper bookMapper;
    private final BookService bookService;

     //게시글 목록
    @GetMapping("/books")
    public String list(@RequestParam(defaultValue = "1") int page, Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);

        int pageSize = 10; // 최대 가져오는 행의 개수
        int blockSize = 10;       // 한 화면에 표시할 페이지 번호 수
        int totalCount = bookService.count(); // 총 게시글 수
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);
        int offset = (page - 1) * pageSize;  // 데이터를 몇 개를 건너뛸지

        // 페이지네비게이션 계산
        int currentBlock = (page - 1) / blockSize;  // 0-based 블럭 번호
        int startPage = currentBlock * blockSize + 1;
        int endPage = Math.min(startPage + blockSize - 1, totalPages);

        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("blockSize", blockSize);

        return "list";
    }

    // 글 작성 폼
    @GetMapping("/books/new")
    public String createForm() {
        return "form";
    }

    // 글 작성 처리
    @PostMapping("/books")
    public String create(@RequestParam String title,
                         @RequestParam String bookname,
                         @RequestParam String content,
                         @RequestParam String writer,
                         @RequestParam double review) {
        Book book = new Book();
        book.setTitle(title);
        book.setBookname(bookname);
        book.setContent(content);
        book.setWriter(writer);
        book.setReview(review);
        bookService.create(book);
        return "redirect:/books";
    }

    // 게시글 상세 보기
    @GetMapping("/books/{id}")
    public String detail(@PathVariable int id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "detail";
    }

    // 글 수정 폼
    @GetMapping("/books/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "form";
    }

    // 글 수정 처리
    @PostMapping("/books/{id}/edit")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String bookname,
                         @RequestParam String content,
                         @RequestParam String writer,
                         @RequestParam double review) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setBookname(bookname);
        book.setContent(content);
        book.setWriter(writer);
        book.setReview(review);
        bookService.update(book);
        return "redirect:/books/" + id;
    }

    // 글 삭제 처리
    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
