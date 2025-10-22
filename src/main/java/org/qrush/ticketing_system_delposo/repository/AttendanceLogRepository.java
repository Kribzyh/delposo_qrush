package org.qrush.ticketing_system_delposo.repository;

import org.qrush.ticketing_system_delposo.entity.AttendanceLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLogEntity, Long> {
}
