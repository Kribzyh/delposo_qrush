package org.qrush.ticketing_system_delposo.repository;

import org.qrush.ticketing_system_delposo.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
}
