package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.ContactMessageDto;
import com.portfolio.nammatech.Service.ContactMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.CONTACT_MESSAGES;

@RestController
@RequestMapping(CONTACT_MESSAGES)
@RequiredArgsConstructor
@Slf4j
public class ContactMessageController {

    private final ContactMessageService contactMessageService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ContactMessageDto dto) {
        return contactMessageService.create(dto);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return contactMessageService.getAll();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getByStatus(@PathVariable String status) {
        return contactMessageService.getByStatus(status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return contactMessageService.getById(id);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestParam String status) {
        return contactMessageService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return contactMessageService.delete(id);
    }
}
