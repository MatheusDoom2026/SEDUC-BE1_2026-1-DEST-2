package com.sedu2.gta_vi.Service;

import com.sedu2.gta_vi.Entity.Armas;
import com.sedu2.gta_vi.Entity.Armas;
import com.sedu2.gta_vi.Repository.ArmasRepository;
import com.sedu2.gta_vi.Repository.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class ArmasService {

        private final ArmasRepository armasRepository;

        public ArmasService(ArmasRepository armasRepository) {
            this.armasRepository = armasRepository;
        }

        public void cadastrar(Armas a) {
            armasRepository.save(a);
        }

        public List<Armas> mostrar () {
            return armasRepository.findAll();
        }

        public void deletar (long id) {
            armasRepository.deleteById(id);
        }
        @Transactional
        public void alterar (long id, Armas a) {
            Armas armas = armasRepository.getReferenceById(id);
            armas.setNome_da_arma(a.getNome_da_arma());
            armas.setFabricante(armas.getDescricao());
            armas.setCategoria(armas.getCategoria());
            armas.setDescricao(a.getDescricao());
        }

    }


