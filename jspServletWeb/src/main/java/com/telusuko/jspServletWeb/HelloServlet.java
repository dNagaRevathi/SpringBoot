
package com.telusuko.jspServletWeb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloServlet  {

    @GetMapping("/")
    public String hello() {
        System.out.println("Hello World");
        return "index"; // maps to /WEB-INF/jsp/index.jsp

    }
}


