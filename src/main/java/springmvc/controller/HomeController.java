package springmvc.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    @RequestMapping("/home")
    public String home(Model model)
    {
        System.out.println("This is home url");

        model.addAttribute("name","nitin_rajput");
        model.addAttribute("ID",654);

        List<String> dost=new ArrayList<>();
        dost.add("monkey");
        dost.add("cat");
        dost.add("rat");


        model.addAttribute("A",dost);
        return "index";
    }

    @RequestMapping("/about")
    public String about()
    {
        System.out.println("This is About Page");
        return "about";
    }

    @RequestMapping("/services")
    public String services()
    {
        System.out.println("This is service Page");
        return "services";

    }

    @RequestMapping("/help")
    public ModelAndView help()
    {
        ModelAndView mv=new ModelAndView();
        mv.addObject("name","Prem");
        mv.addObject("Age","55");


        mv.setViewName("help");
        return mv;
    }

}
