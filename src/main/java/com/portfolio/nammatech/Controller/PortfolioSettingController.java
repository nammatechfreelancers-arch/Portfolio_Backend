package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Model.PortfolioSettingDto;
import com.portfolio.nammatech.Service.PortfolioSettingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.PORTFOLIO_SETTINGS;

@RestController
@RequestMapping(PORTFOLIO_SETTINGS)
@RequiredArgsConstructor
@Slf4j
public class PortfolioSettingController {

    private final PortfolioSettingService portfolioSettingService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody PortfolioSettingDto dto) {
        return portfolioSettingService.create(dto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        return portfolioSettingService.getByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return portfolioSettingService.getById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PortfolioSettingDto dto) {
        return portfolioSettingService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return portfolioSettingService.delete(id);
    }
}
