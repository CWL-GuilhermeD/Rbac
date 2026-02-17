package br.com.gdev.Rbac.domain;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;


@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)

public abstract class AuditableModel {
	
    @CreatedDate
    protected LocalDateTime createdAt;

    @CreatedBy
    protected String createdBy;

    @LastModifiedDate
    protected LocalDateTime updatedAt;

    @LastModifiedBy
    protected String updatedBy;
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    
    public String getCreatedBy() { return createdBy; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    public String getUpdatedBy() { return updatedBy; }
}
