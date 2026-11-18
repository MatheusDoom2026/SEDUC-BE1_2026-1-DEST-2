package com.sedu2.gta_vi.Controller;

import com.sedu2.gta_vi.Entity.Armas;
import com.sedu2.gta_vi.Service.ArmasService;
import com.sedu2.gta_vi.Service.PersonagemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("api/armas")
@RestController

public class ArmasController {

        private final ArmasService service;
        public ArmasController(ArmasService service) {
            this.service = service;
        }

        @PostMapping
        public void criar(@RequestBody Armas a){
            service.cadastrar(a);

        }

        @GetMapping
        public List<Armas> mostrar() {
            return service.mostrar();
        }

        @DeleteMapping("/{id}")
        public void deletar(@PathVariable("id") long id) {
            service.deletar(id);
        }

        @PutMapping("/{id}")
        public void alterar(@PathVariable long id,
                            @RequestBody Armas a) {
            service.alterar(id, a);
        }


    }

