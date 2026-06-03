package org.example.ex5.controller;

import org.example.ex5.service.GameSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
public class GameController {

    @Autowired
    private GameSecurityService gameSecurityService;

    @Secured({
            "ROLE_GAME_MODERATOR",
            "ROLE_ADMIN"
    })
    @PutMapping("/{gameId}")
    public String updateGame(
            @PathVariable Long gameId) {

        return "Game updated";
    }

    @Secured({
            "ROLE_GAME_MODERATOR",
            "ROLE_ADMIN"
    })
    @DeleteMapping("/{gameId}")
    public String deleteGame(
            @PathVariable Long gameId) {

        return "Game deleted";
    }

    @PreAuthorize(
            "hasRole('ADMIN') or " +
                    "@gameSecurityService.canModerateGame(" +
                    "#gameId, authentication.name)"
    )
    @PostMapping("/{gameId}/review")
    public String reviewGame(
            @PathVariable Long gameId) {

        return "Game reviewed";
    }

    @PreAuthorize(
            "isAuthenticated() and " +
                    "@gameSecurityService.canPurchaseItem(" +
                    "#itemId, authentication.name)"
    )
    @PostMapping("/items/{itemId}/buy")
    public String buyItem(
            @PathVariable Long itemId) {

        return "Item purchased";
    }
}