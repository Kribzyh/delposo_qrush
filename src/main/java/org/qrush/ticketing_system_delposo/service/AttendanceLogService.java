package org.qrush.ticketing_system_delposo.service;

import org.qrush.ticketing_system_delposo.entity.AttendanceLogEntity;
import org.qrush.ticketing_system_delposo.repository.AttendanceLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceLogService {

    private final AttendanceLogRepository attendanceLogRepository;

    public AttendanceLogService(AttendanceLogRepository attendanceLogRepository) {
        this.attendanceLogRepository = attendanceLogRepository;
    }

    public List<AttendanceLogEntity> getAllLogs() {
        return attendanceLogRepository.findAll();
    }

    public Optional<AttendanceLogEntity> getLogById(Long id) {
        return attendanceLogRepository.findById(id);
    }

    public AttendanceLogEntity createLog(AttendanceLogEntity log) {
        return attendanceLogRepository.save(log);
    }

    public void deleteLog(Long id) {
        attendanceLogRepository.deleteById(id);
    }
}
