package com.example.gestion_rdv.repository;

import com.example.gestion_rdv.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByDestinataireIdOrderByCreatedAtDesc(Long destinataireId);

    @Query("SELECT n FROM Notification n WHERE n.destinataire.id = :userId AND n.lue = false " +
            "ORDER BY n.createdAt DESC")
    List<Notification> findNonLuesByUserId(@Param("userId") Long userId);

    long countByDestinataireIdAndLueFalse(Long destinataireId);

    void deleteByDestinataireId(Long destinataireId);
}
