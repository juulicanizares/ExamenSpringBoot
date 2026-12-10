package com.campustech.hub.repository;

import com.campustech.hub.model.WorkshopRaiting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopResourceRepository extends JpaRepository<WorkshopRaiting, Long> {

    List<WorkshopRaiting> findByWorkshopId(Long workshopId);
}
