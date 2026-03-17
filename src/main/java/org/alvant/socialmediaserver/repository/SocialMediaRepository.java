package org.alvant.socialmediaserver.repository;

import org.alvant.openapi.model.SocialMedia;
import org.alvant.socialmediaserver.model.SocialMediaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocialMediaRepository extends JpaRepository<SocialMediaEntity, Long> {
}
