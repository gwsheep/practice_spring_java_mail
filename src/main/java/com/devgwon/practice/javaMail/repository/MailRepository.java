package com.devgwon.practice.javaMail.repository;

import com.devgwon.practice.javaMail.entity.MailOutbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface MailRepository extends JpaRepository<MailOutbox, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update MailOutbox m 
            set m.mailStatus = :status,
                m.updatedAt = :updatedAt
            where m.id = :id and m.mailStatus = 'READY'    
        """)
    int updateReadyToSending(
            @Param("status") String status, @Param("updatedAt")LocalDateTime updatedAt, @Param("id") Long id);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update MailOutbox m 
            set m.mailStatus = :status,
                m.updatedAt = :updatedAt,
                m.sentAt = :sentAt
            where m.id = :id and m.mailStatus = 'SENDING'    
        """)
    int updateSendingToSent(
            @Param("status") String status, @Param("updatedAt") LocalDateTime updatedAt,
            @Param("sentAt") LocalDateTime sentAt, @Param("id") Long id);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update MailOutbox m 
            set m.mailStatus = :status,
                m.updatedAt = :updatedAt,
                m.errorMessage = :errorMsg
            where m.id = :id and m.mailStatus = 'SENDING'    
        """)
    int updateSendingToFailed(
            @Param("status") String status, @Param("updatedAt")LocalDateTime updatedAt,
            @Param("errorMsg")String errorMessage, @Param("id") Long id);

}