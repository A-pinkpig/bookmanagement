package com.example.bookmanagement.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 全局异常处理器
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理数据库异常
     */
    @ExceptionHandler(DataAccessException.class)
    public String handleDataAccessException(DataAccessException e, RedirectAttributes redirectAttributes) {
        logger.error("数据库操作异常", e);
        redirectAttributes.addFlashAttribute("error", "数据库操作失败，请稍后重试！");
        return "redirect:/book/list";
    }

    /**
     * 处理空指针异常
     */
    @ExceptionHandler(NullPointerException.class)
    public String handleNullPointerException(NullPointerException e, RedirectAttributes redirectAttributes) {
        logger.error("空指针异常", e);
        redirectAttributes.addFlashAttribute("error", "系统错误，请稍后重试！");
        return "redirect:/book/list";
    }

    /**
     * 处理非法参数异常
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(IllegalArgumentException e, RedirectAttributes redirectAttributes) {
        logger.error("参数异常", e);
        redirectAttributes.addFlashAttribute("error", "参数错误：" + e.getMessage());
        return "redirect:/book/list";
    }

    /**
     * 处理所有其他异常
     */
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, RedirectAttributes redirectAttributes) {
        logger.error("系统异常", e);
        redirectAttributes.addFlashAttribute("error", "系统错误，请稍后重试！");
        return "redirect:/book/list";
    }
}

