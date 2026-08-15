package com.example.demo.config.oauth2;

import java.util.Map;

/**
 * Custom OAuth2 user info to handle user data from different OAuth2 providers.
 * This class normalizes user attributes from different providers (Google, GitHub, etc.)
 */
public class CustomOAuth2UserInfo {
    private String id;
    private String name;
    private String email;
    private String picture;
    private Map<String, Object> attributes;

    public CustomOAuth2UserInfo(Map<String, Object> attributes) {
        this.attributes = attributes;
        extractAttributes();
    }

    private void extractAttributes() {
        // Handle different provider attribute names
        if (attributes.containsKey("sub")) {
            // Google
            this.id = (String) attributes.get("sub");
            this.name = (String) attributes.get("name");
            this.email = (String) attributes.get("email");
            this.picture = (String) attributes.get("picture");
        } else if (attributes.containsKey("id")) {
            // GitHub and others
            this.id = String.valueOf(attributes.get("id"));
            this.name = (String) attributes.get("name");
            this.email = (String) attributes.get("email");
            // GitHub uses avatar_url
            this.picture = (String) attributes.get("avatar_url");
            
            // Handle case where name might be null (use login instead)
            if (this.name == null && attributes.containsKey("login")) {
                this.name = (String) attributes.get("login");
            }
            
            // Handle case where email might be null
            if (this.email == null && attributes.containsKey("email")) {
                this.email = (String) attributes.get("email");
            }
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPicture() {
        return picture;
    }

    public Map<String, Object> getAttributes() {
        return attributes;
    }
}