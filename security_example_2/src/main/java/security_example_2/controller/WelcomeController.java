package security_example_2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class WelcomeController {

    @GetMapping("/welcome")
    public String Hii() {
        return "Welcome Devil Bhai Ab TUh Programmmer Bann Gya h Inshallah GGood Luck Bhai";
    }

    @GetMapping("/Hello")
    public String Hello() {
        return "Alhamdulillah";
    }


}
