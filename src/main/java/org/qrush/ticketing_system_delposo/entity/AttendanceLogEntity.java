package org.qrush.ticketing_system_delposo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_log")
public class AttendanceLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logID;


    @Column(nullable = false)
    private LocalDateTime start_time;

    @Column(nullable = false)
    private String status;

    @Column
    private Integer re_entry;

    // Getters and Setters
    public Long getLogID() {
        return logID;
    }

    public void setLogID(Long logID) {
        this.logID = logID;
    }
    

    public LocalDateTime getStart_time() {
        return start_time;
    }

    public void setStart_time(LocalDateTime start_time) {
        this.start_time = start_time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getRe_entry() {
        return re_entry;
    }

    public void setRe_entry(Integer re_entry) {
        this.re_entry = re_entry;
    }
}
