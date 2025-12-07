package net.kanth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.kanth.entity.EntityDemoUser;

public interface RepoEntityUser extends JpaRepository<EntityDemoUser, Long>{

}
