package br.ifpe.jaboatao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.ifpe.jaboatao.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {

}
