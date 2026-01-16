package com.example.bookmanagement.service.impl;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.mapper.BookMapper;
import com.example.bookmanagement.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 图书服务实现类
 */
@Service
public class BookServiceImpl implements BookService {

    private static final Logger logger = LoggerFactory.getLogger(BookServiceImpl.class);

    private final BookMapper bookMapper;

    @Autowired
    public BookServiceImpl(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    @Override
    public List<Book> getBookList(String bookNumber, String bookName, String author, String category) {
        logger.debug("查询图书列表 - 书号: {}, 书名: {}, 作者: {}, 类别: {}", bookNumber, bookName, author, category);
        return bookMapper.selectByCondition(bookNumber, bookName, author, category);
    }

    @Override
    public Book getBookById(Long id) {
        logger.debug("根据ID查询图书 - ID: {}", id);
        return bookMapper.selectById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addBook(Book book) {
        logger.info("新增图书 - 书号: {}, 书名: {}", book.getBookNumber(), book.getBookName());
        // 检查书号是否已存在
        if (isBookNumberExists(book.getBookNumber(), null)) {
            logger.warn("新增图书失败 - 书号已存在: {}", book.getBookNumber());
            return false;
        }
        int result = bookMapper.insert(book);
        logger.info("新增图书结果 - 影响行数: {}", result);
        return result > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBook(Book book) {
        logger.info("更新图书 - ID: {}, 书号: {}", book.getId(), book.getBookNumber());
        // 检查书号是否已被其他图书使用
        if (isBookNumberExists(book.getBookNumber(), book.getId())) {
            logger.warn("更新图书失败 - 书号已被其他图书使用: {}", book.getBookNumber());
            return false;
        }
        int result = bookMapper.update(book);
        logger.info("更新图书结果 - 影响行数: {}", result);
        return result > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBook(Long id) {
        logger.info("删除图书 - ID: {}", id);
        int result = bookMapper.deleteById(id);
        logger.info("删除图书结果 - 影响行数: {}", result);
        return result > 0;
    }

    @Override
    public boolean isBookNumberExists(String bookNumber, Long excludeId) {
        Book existingBook = bookMapper.selectByBookNumber(bookNumber);
        if (existingBook == null) {
            return false;
        }
        // 如果提供了excludeId，则排除该ID的图书
        if (excludeId != null && existingBook.getId().equals(excludeId)) {
            return false;
        }
        return true;
    }
}

