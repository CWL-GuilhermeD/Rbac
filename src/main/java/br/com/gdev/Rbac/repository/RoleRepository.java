package br.com.gdev.Rbac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gdev.Rbac.domain.RoleModel;

public interface RoleRepository extends JpaRepository<RoleModel, Long>{

}
