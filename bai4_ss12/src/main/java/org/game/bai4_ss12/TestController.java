package org.game.bai4_ss12;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Kết nối thành công tới hệ thống xét nghiệm (Port 8081)!";
    }
}
//http://localhost:8081/api/v1/hello dùng link này để test