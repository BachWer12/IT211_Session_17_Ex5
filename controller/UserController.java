package org.example.ex5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PreAuthorize(
            "#userId == authentication.principal.id " +
                    "or hasRole('ADMIN')"
    )
    @PutMapping("/{userId}")
    public String updateProfile(
            @PathVariable Long userId) {

        return "Profile updated";
    }

    @PreAuthorize(
            "hasRole('ADMIN') or " +
                    "@userSecurityService.isCommentOwner(" +
                    "#commentId, authentication.name)"
    )
    @DeleteMapping("/comments/{commentId}")
    public String deleteComment(
            @PathVariable Long commentId) {

        return "Comment deleted";
    }

    @Secured("ROLE_ADMIN")
    @GetMapping("/admin/statistics")
    public String viewStatistics() {

        return "System statistics";
    }

    @Secured("ROLE_ADMIN")
    @DeleteMapping("/{userId}")
    public String deleteUser(
            @PathVariable Long userId) {

        return "User deleted";
    }
}