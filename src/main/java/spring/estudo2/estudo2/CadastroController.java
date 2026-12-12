package spring.estudo2.estudo2;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class CadastroController {

    @GetMapping("/boasVindas")
    public String boasVindas() {
        return "Bem-vindo ao sistema de cadastro!";
    }

    @GetMapping("/sobre")
    public String sobre() {
        return "Este é um sistema de cadastro de clientes desenvolvido com Spring Boot.";
    }
}
