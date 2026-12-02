package io.github.ds.planeja.dominio.cartao;

import io.github.ds.planeja.dominio.cartao.model.CartaoEntity;
import org.springframework.boot.json.JacksonJsonParser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CartaoRepository extends JpaRepository <CartaoEntity, UUID> {

    //Optional pois pode existir ou não

    Optional<CartaoEntity> findByNome(String nome);

}


