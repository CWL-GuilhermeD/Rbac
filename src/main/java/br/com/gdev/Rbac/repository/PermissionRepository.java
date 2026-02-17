package br.com.gdev.Rbac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gdev.Rbac.domain.PermissionModel;

public interface PermissionRepository extends JpaRepository<PermissionModel, Long>{

}
