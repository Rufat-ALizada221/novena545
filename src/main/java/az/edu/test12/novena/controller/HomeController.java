package az.edu.test12.novena.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    @GetMapping("/")

    public String index () {

        return "index.html";
    }


    @GetMapping("about")

    public String about () {
        return "about.html";
    }

    @GetMapping("blog-sidebar")

    public String blogSidebar() {
        return "blog-sidebar.html";
    }



    @GetMapping("blog-single")

    public String blogSingle () {
        return "blog-single.html";
    }


    @GetMapping("confirmation")

    public String confirmation () {
        return "confirmation.html";
    }

    @GetMapping("contact")

    public String contact () {
        return "contact.html";
    }

    @GetMapping("department")

    public String department () {
        return "department.html";
    }

    @GetMapping("department-single")

    public String departmentSingle () {
        return "department-single.html";
    }

    @GetMapping("doctor")

    public String doctor () {
        return "doctor.html";
    }

    @GetMapping("doctor-single")

    public String doctorSingle () {
        return "doctor-single.html";
    }

    @GetMapping("documentation")

    public String documentation () {
        return "documentation.html";
    }



    @GetMapping("service")

    public String service () {
        return "service.html";
    }


    @GetMapping("appoinment")

    public String appoinment () {
        return "appoinment.html";
    }




















}
