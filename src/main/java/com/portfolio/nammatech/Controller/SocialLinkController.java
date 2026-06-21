package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.SocialLinkDto;
import com.portfolio.nammatech.Service.SocialLinkService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.SOCIAL_LINKS;

@RestController
@RequestMapping(SOCIAL_LINKS)
@RequiredArgsConstructor
@Slf4j
public class SocialLinkController {

    private final SocialLinkService socialLinkService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SocialLinkDto dto) {
        return socialLinkService.create(dto);
    }

    @GetMapping("/profile/{profileId}")
    public ResponseEntity<?> getByProfileId(@PathVariable Long profileId) {
        return socialLinkService.getByProfileId(profileId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return socialLinkService.getById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SocialLinkDto dto) {
        return socialLinkService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return socialLinkService.delete(id);
    }
}
