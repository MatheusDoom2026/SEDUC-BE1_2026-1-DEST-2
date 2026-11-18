package com.sedu2.gta_vi.Service;

import com.sedu2.gta_vi.Entity.Personagem;
import com.sedu2.gta_vi.Repository.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonagemService {

    private final PersonagemRepository personagemRepository;

public PersonagemService(PersonagemRepository personagemRepository) {
    this.personagemRepository = personagemRepository;
}

    public void cadastrar(Personagem p) {
        personagemRepository.save(p);
    }

    public List<Personagem> mostrar () {
         return personagemRepository.findAll();
    }

    public void deletar (long id) {
    personagemRepository.deleteById(id);
    }
    @Transactional
    public void alterar (long id, Personagem p) {
        Personagem personagem = personagemRepository.getReferenceById(id);
        personagem.setNome(p.getNome());
        personagem.setApelido(personagem.getApelido());
        personagem.setCategoria(personagem.getCategoria());
        personagem.setDescricao(p.getDescricao());
    }

}
