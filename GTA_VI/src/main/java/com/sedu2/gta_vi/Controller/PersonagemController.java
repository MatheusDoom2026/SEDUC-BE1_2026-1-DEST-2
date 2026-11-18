package com.sedu2.gta_vi.Controller;

import com.sedu2.gta_vi.Entity.Personagem;
import com.sedu2.gta_vi.Service.PersonagemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping ("api/personagens")
@RestController
public class PersonagemController {

    private final PersonagemService service;

    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @PostMapping
    public void criar(@RequestBody Personagem p){
        service.cadastrar(p);

    }

    @GetMapping
    public List<Personagem> mostrar() {
        return service.mostrar();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id") long id) {
        service.deletar(id);
    }

    @PutMapping("/{id}")
    public void alterar(@PathVariable long id,
                        @RequestBody Personagem p) {
        service.alterar(id, p);
    }


}
