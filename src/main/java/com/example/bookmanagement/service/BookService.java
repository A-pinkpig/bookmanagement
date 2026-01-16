package com.example.bookmanagement.service;

import com.example.bookmanagement.entity.Book;
import java.util.List;

/**
 * 图书服务接口
 */
public interface BookService {

    /**
     * 根据条件查询图书列表
     * @param bookNumber 书号
     * @param bookName 书名
     * @param author 作者
     * @param category 类别
     * @return 图书列表
     */
    List<Book> getBookList(String bookNumber, String bookName, String author, String category);

    /**
     * 根据ID查询图书
     * @param id 主键ID
     * @return 图书信息
     */
    Book getBookById(Long id);

    /**
     * 新增图书
     * @param book 图书信息
     * @return 是否成功
     */
    boolean addBook(Book book);

    /**
     * 更新图书信息
     * @param book 图书信息
     * @return 是否成功
     */
    boolean updateBook(Book book);

    /**
     * 删除图书
     * @param id 主键ID
     * @return 是否成功
     */
    boolean deleteBook(Long id);

    /**
     * 检查书号是否存在
     * @param bookNumber 书号
     * @param excludeId 排除的ID（用于编辑时检查）
     * @return 是否存在
     */
    boolean isBookNumberExists(String bookNumber, Long excludeId);
}

