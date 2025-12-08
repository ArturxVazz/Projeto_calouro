package com.vestibulando.repository;

import com.vestibulando.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
    Optional<UserEntity> findByNome (String nome);

    Optional<UserEntity> findByemail(String email);

    Optional<UserEntity> findBysenha (String senha);
}
