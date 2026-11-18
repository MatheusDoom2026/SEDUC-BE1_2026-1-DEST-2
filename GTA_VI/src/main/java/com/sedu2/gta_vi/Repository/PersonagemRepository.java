package com.sedu2.gta_vi.Repository;

import com.sedu2.gta_vi.Entity.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonagemRepository  extends JpaRepository<Personagem,Long> {

}
