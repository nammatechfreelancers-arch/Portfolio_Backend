package com.portfolio.nammatech.Controller;

import com.portfolio.nammatech.Service.PublicPortfolioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.portfolio.nammatech.ConstUrls.PortfolioUrlConst.PUBLIC_PORTFOLIO;

@RestController
@RequestMapping(PUBLIC_PORTFOLIO)
@RequiredArgsConstructor
@Slf4j
public class PublicPortfolioController {

    private final PublicPortfolioService publicPortfolioService;

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return publicPortfolioService.getPublicUserList();
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getPortfolio(@PathVariable Long userId) {
        return publicPortfolioService.getPortfolioByUserId(userId);
    }
}
