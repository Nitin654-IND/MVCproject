package springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactController {
    @RequestMapping("/contact")
    public String showForm()
    {
        return "contact";
    }

    @RequestMapping(path ="/process",method = RequestMethod.POST)
    public String handleform(@RequestParam("email") String useremail,
                             @RequestParam("username") String username,
                             @RequestParam("password") String password,
                             Model model)
    {
        User user =new User();
        user.setEmail(useremail);
        user.setUsername(username);
        user.setPassword(password);

        System.out.println(user);

//        System.out.println("Email "+useremail);
//        System.out.println("username "+username);
//        System.out.println("Password "+password);

//        model.addAttribute("name",username);
//        model.addAttribute("email",useremail);
//        model.addAttribute("password",password);
        model.addAttribute("user",user);
        return "success";
    }
}
