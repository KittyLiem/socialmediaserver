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
    public ResponseEntity<SocialMedia> updateSocialMedia(Long id) {
        SocialMediaEntity socialMediaEntity = socialMediaRepository.findById(id)
                .orElseThrow();
        socialMediaEntity.setName(socialMediaEntity.getName());
        return ResponseEntity.ok(mapToDto(socialMediaEntity));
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
    public ResponseEntity<List<SocialMedia>> getSocialMediaById(Long id) {
        List<SocialMediaEntity> entities = socialMediaRepository.findAllById(Collections.singletonList(id));

        List<SocialMedia> dtoList = entities.stream()
                .filter(entity -> entity.getId().equals(id))
                .map(this::mapToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtoList);
    }

    @Override
    public ResponseEntity<Void> deleteSocialMedia(Long id) {
        if (socialMediaRepository.existsById(id)) {
            socialMediaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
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
