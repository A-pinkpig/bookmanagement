package com.example.bookmanagement.controller;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

/**
 * 图书控制器
 */
@Controller
@RequestMapping("/book")
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * 跳转到图书列表页面（支持条件查询）
     */
    @GetMapping("/list")
    public String toBookListPage(@RequestParam(required = false) String bookNumber,
                                  @RequestParam(required = false) String bookName,
                                  @RequestParam(required = false) String author,
                                  @RequestParam(required = false) String category,
                                  Model model) {
        logger.debug("查询图书列表 - 书号: {}, 书名: {}, 作者: {}, 类别: {}", bookNumber, bookName, author, category);
        
        // 防止XSS攻击，对输入进行清理（Spring会自动处理，这里只是记录）
        List<Book> bookList = bookService.getBookList(bookNumber, bookName, author, category);
        model.addAttribute("bookList", bookList);
        model.addAttribute("bookNumber", bookNumber != null ? bookNumber.trim() : "");
        model.addAttribute("bookName", bookName != null ? bookName.trim() : "");
        model.addAttribute("author", author != null ? author.trim() : "");
        model.addAttribute("category", category != null ? category.trim() : "");
        return "book-list";
    }

    /**
     * 跳转到新增图书页面
     */
    @GetMapping("/add")
    public String toAddPage(Model model) {
        model.addAttribute("book", new Book());
        return "book-add";
    }

    /**
     * 新增图书
     */
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute Book book, BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        // 数据校验
        if (bindingResult.hasErrors()) {
            return "book-add";
        }

        // 检查书号是否已存在
        if (bookService.isBookNumberExists(book.getBookNumber(), null)) {
            bindingResult.rejectValue("bookNumber", "error.bookNumber", "书号已存在，请使用其他书号");
            return "book-add";
        }

        // 价格校验
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            bindingResult.rejectValue("price", "error.price", "价格必须大于等于0");
            return "book-add";
        }

        boolean success = bookService.addBook(book);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "新增图书成功！");
        } else {
            redirectAttributes.addFlashAttribute("error", "新增图书失败，请重试！");
        }
        return "redirect:/book/list";
    }

    /**
     * 跳转到编辑图书页面
     */
    @GetMapping("/edit/{id}")
    public String toEditPage(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        if (id == null || id <= 0) {
            redirectAttributes.addFlashAttribute("error", "无效的图书ID！");
            return "redirect:/book/list";
        }
        
        Book book = bookService.getBookById(id);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "图书不存在！");
            return "redirect:/book/list";
        }
        model.addAttribute("book", book);
        return "book-edit";
    }

    /**
     * 更新图书信息
     */
    @PostMapping("/update")
    public String updateBook(@Valid @ModelAttribute Book book, BindingResult bindingResult,
                            RedirectAttributes redirectAttributes) {
        // 数据校验
        if (bindingResult.hasErrors()) {
            return "book-edit";
        }

        // 检查书号是否已被其他图书使用
        if (bookService.isBookNumberExists(book.getBookNumber(), book.getId())) {
            bindingResult.rejectValue("bookNumber", "error.bookNumber", "书号已存在，请使用其他书号");
            return "book-edit";
        }

        // 价格校验
        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            bindingResult.rejectValue("price", "error.price", "价格必须大于等于0");
            return "book-edit";
        }

        boolean success = bookService.updateBook(book);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "更新图书信息成功！");
        } else {
            redirectAttributes.addFlashAttribute("error", "更新图书信息失败，请重试！");
        }
        return "redirect:/book/list";
    }

    /**
     * 删除图书（使用POST方法更安全）
     */
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (id == null || id <= 0) {
            redirectAttributes.addFlashAttribute("error", "无效的图书ID！");
            return "redirect:/book/list";
        }
        
        Book book = bookService.getBookById(id);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "图书不存在！");
            return "redirect:/book/list";
        }
        
        boolean success = bookService.deleteBook(id);
        if (success) {
            logger.info("删除图书成功 - ID: {}, 书名: {}", id, book.getBookName());
            redirectAttributes.addFlashAttribute("message", "删除图书成功！");
        } else {
            logger.error("删除图书失败 - ID: {}", id);
            redirectAttributes.addFlashAttribute("error", "删除图书失败，请重试！");
        }
        return "redirect:/book/list";
    }
}

