package com.example.bookmanagement.mapper;

import com.example.bookmanagement.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 图书数据访问层
 */
@Mapper
public interface BookMapper {

    /**
     * 根据条件查询图书列表
     * @param bookNumber 书号
     * @param bookName 书名
     * @param author 作者
     * @param category 类别
     * @return 图书列表
     */
    List<Book> selectByCondition(@Param("bookNumber") String bookNumber,
                                 @Param("bookName") String bookName,
                                 @Param("author") String author,
                                 @Param("category") String category);

    /**
     * 根据ID查询图书
     * @param id 主键ID
     * @return 图书信息
     */
    Book selectById(Long id);

    /**
     * 根据书号查询图书
     * @param bookNumber 书号
     * @return 图书信息
     */
    Book selectByBookNumber(String bookNumber);

    /**
     * 新增图书
     * @param book 图书信息
     * @return 影响行数
     */
    int insert(Book book);

    /**
     * 更新图书信息
     * @param book 图书信息
     * @return 影响行数
     */
    int update(Book book);

    /**
     * 根据ID删除图书
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(Long id);
}

