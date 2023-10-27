package com.yq.service.impl;


import com.yq.service.BookService;
import org.springframework.stereotype.Service;

/**
 * 纯注解开发core container
 */
/*@Component("bookService")*/
@Service
public class BookServiceImpl implements BookService {
    public  void save(){
        System.out.println("BookServiceImpl ...");
    }

}
