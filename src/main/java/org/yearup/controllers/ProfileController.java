package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@CrossOrigin()
@RequestMapping("/profile")
@PreAuthorize("isAuthenticated()")
public class ProfileController {

    private UserService userService;
    private ProfileService profileService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    @GetMapping
    public Profile getProfile(Principal principal, int id) {

        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        return profileService.getByUserId(userId);
    }

    @PutMapping
    public Profile update(Principal principal, @RequestBody Profile profile) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        if (profileService.getByUserId(userId) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return profileService.update(userId, profile);

    }
}
