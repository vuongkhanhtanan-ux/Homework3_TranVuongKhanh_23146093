package com.example.demo; // Thay bằng tên package của bạn

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        // Thay DemoApplication.class bằng tên lớp chính chứa hàm main của bạn
        return application.sources(DemoApplication.class);
    }

}
