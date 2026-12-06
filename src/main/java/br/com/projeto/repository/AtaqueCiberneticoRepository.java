package br.com.projeto.repository;

import br.com.projeto.AtaqueCibernetico;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acesso aos registros de ataques cibernéticos persistidos no PostgreSQL. */
public interface AtaqueCiberneticoRepository extends JpaRepository<AtaqueCibernetico, Long> {
}
