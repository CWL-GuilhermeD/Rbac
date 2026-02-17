package br.com.gdev.Rbac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gdev.Rbac.domain.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Long>{

}
