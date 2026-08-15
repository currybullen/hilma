package com.example.demo.config.oauth2;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

/**
 * Custom OAuth2 user service to handle user loading from OAuth2 providers.
 * Extends DefaultOAuth2UserService to add custom logic for processing user info.
 */
@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        
        // Log the OAuth2 provider registration ID for debugging
        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        System.out.println("OAuth2 Login via: " + registrationId);
        
        // Can add custom logic here, such as:
        // - Saving user info to database
        // - Merging accounts
        // - Setting custom authorities based on user info
        
        return oAuth2User;
    }
}