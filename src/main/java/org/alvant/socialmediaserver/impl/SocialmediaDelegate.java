package org.alvant.socialmediaserver.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.alvant.openapi.api.SocialmediasApiDelegate;
import org.alvant.openapi.model.SocialMedia;
import org.alvant.openapi.model.SocialMediaRequest;
import org.alvant.socialmediaserver.model.SocialMediaEntity;
import org.alvant.socialmediaserver.repository.SocialMediaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class SocialmediaDelegate implements SocialmediasApiDelegate {

    private static final String SOCIAL_MEDIA_NOT_FOUND = "Social Media not found";
    private static final String SOCIAL_MEDIA_ALREADY_EXISTS = "Social Media already exists";
    private static final String SOCIAL_MEDIA_DELETED = "Social Media deleted";
    private static final String SOCIAL_MEDIA_UPDATED = "Social Media updated";
    private static final String SOCIAL_MEDIA_CREATED = "Social Media created";
    private static final String SOCIAL_MEDIA_LIST_EMPTY = "Social Media list is empty";

    private final SocialMediaRepository socialMediaRepository;

    public SocialmediaDelegate(SocialMediaRepository socialMediaRepository) {
        this.socialMediaRepository = socialMediaRepository;
    }

    @Override
    public ResponseEntity<SocialMedia> createSocialMedia(SocialMediaRequest socialMediaRequest) {
        SocialMediaEntity socialMediaEntity = new SocialMediaEntity();
        socialMediaEntity.setName(socialMediaRequest.getSocialMediaName());
        socialMediaEntity.setUrl(socialMediaRequest.getLink());
        SocialMediaEntity savedSocialMediaEntity = socialMediaRepository.save(socialMediaEntity);

        return new ResponseEntity<>(mapToDto(savedSocialMediaEntity), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<SocialMedia> updateSocialMedia(Long id, SocialMediaRequest socialMediaRequest) {
        //TODO: Implement update
        return socialMediaRepository.findById(id)
                .map(existing -> {
                    existing.setName(socialMediaRequest.getSocialMediaName());
                    existing.setUrl(socialMediaRequest.getLink());
                    SocialMediaEntity saved = socialMediaRepository.save(existing);
                    return ResponseEntity.ok(mapToDto(saved));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<List<SocialMedia>> getAllSocialMedias() {
        List<SocialMediaEntity> entities = socialMediaRepository.findAll();
        if (entities.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        } else {
            return ResponseEntity.ok(entities.stream().map(this::mapToDto).collect(Collectors.toList()));
        }
    }

    @Override
    public ResponseEntity<SocialMedia> getSocialMediaById(Long id) {
        return socialMediaRepository.findById(id)
                .map(this::mapToDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<List<SocialMedia>> deleteSocialMedia(Long id) {
        if (socialMediaRepository.existsById(id)) {
            socialMediaRepository.deleteById(id);
            return getAllSocialMedias();
        }
        return ResponseEntity.notFound().build();
    }

    private SocialMedia mapToDto(SocialMediaEntity socialMediaEntity) {
        SocialMedia socialMedia = new SocialMedia();
        socialMedia.setId(socialMediaEntity.getId());
        socialMedia.setSocialMediaName(socialMediaEntity.getName());
        socialMedia.setLink(socialMediaEntity.getUrl());
        return socialMedia;
    }

}
