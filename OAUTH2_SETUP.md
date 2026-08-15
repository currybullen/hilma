# OAuth2 Authentication Setup Guide

This document explains how to configure and use OAuth2 authentication in the Book Management application.

## Overview

The application now supports OAuth2 authentication with the following providers:
- **Google** - Users can sign in with their Google accounts
- **GitHub** - Users can sign in with their GitHub accounts

## Configuration

### 1. Google OAuth2 Setup

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Enable the "Google+ API" or "People API"
4. Go to "Credentials" → "Create Credentials" → "OAuth 2.0 Client ID"
5. Configure the OAuth consent screen with your app details
6. Create credentials with the following settings:
   - **Application type**: Web application
   - **Authorized redirect URIs**: `http://localhost:8080/login/oauth2/code/google`
7. Copy the Client ID and Client Secret

### 2. GitHub OAuth2 Setup

1. Go to GitHub Settings → Developer settings → OAuth Apps
2. Click "New OAuth App"
3. Fill in the application details:
   - **Application name**: Book Management (or your app name)
   - **Homepage URL**: `http://localhost:8080`
   - **Authorization callback URL**: `http://localhost:8080/login/oauth2/code/github`
4. Register the application
5. Copy the Client ID and generate a new Client Secret

### 3. Configure Application Properties

Set the OAuth2 credentials using environment variables (recommended) or update `application.yaml`:

**Using Environment Variables:**
```bash
export GOOGLE_CLIENT_ID=your-google-client-id
export GOOGLE_CLIENT_SECRET=your-google-client-secret
export GITHUB_CLIENT_ID=your-github-client-id
export GITHUB_CLIENT_SECRET=your-github-client-secret
```

**Or update `src/main/resources/application.yaml`:**
```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: your-google-client-id
            client-secret: your-google-client-secret
          github:
            client-id: your-github-client-id
            client-secret: your-github-client-secret
```

## Running the Application

1. Build the project:
```bash
./gradlew build
```

2. Run the application:
```bash
./gradlew bootRun
```

3. Navigate to `http://localhost:8080`

## Features

### Security Configuration

- All endpoints except `/`, `/home`, `/login`, `/oauth2/**`, and `/error` require authentication
- OAuth2 login is configured with custom success/failure handlers
- Logout functionality clears session and cookies
- CSRF protection is enabled (except for H2 console)

### User Flow

1. User visits the application
2. Redirected to login page with OAuth2 provider options
3. User selects a provider (Google or GitHub)
4. User authenticates with the provider
5. Redirected back to the application's `/books` page
6. User information is displayed in the navbar
7. User can logout, which clears the session

### Protected Endpoints

- `/books` - Main application page (requires authentication)
- Any other endpoints you add will also require authentication by default

## Architecture

The OAuth2 implementation follows these principles:

1. **OAuth2SecurityConfig** - Central security configuration
   - Configures HTTP security
   - Sets up OAuth2 login
   - Configures logout handling

2. **CustomOAuth2UserService** - Custom user service
   - Extends Spring's DefaultOAuth2UserService
   - Can be extended to save user data or set custom authorities

3. **CustomOAuth2UserInfo** - User info normalization
   - Handles different attribute names from various providers
   - Provides a unified interface for user data

4. **AuthController** - Login/logout pages
   - Handles login page rendering
   - Manages user session display

## Testing

To test the authentication:

1. Run the application
2. Navigate to `http://localhost:8080`
3. You should be redirected to the login page
4. Click on either "Sign in with Google" or "Sign in with GitHub"
5. Complete the OAuth2 flow
6. Verify you're redirected to the books page with your user info displayed

## Security Considerations

- Never commit actual OAuth2 credentials to version control
- Use environment variables for sensitive configuration
- The application uses HTTPS in production (configure SSL/TLS)
- Session management is handled by Spring Security
- CSRF protection is enabled for all endpoints

## Troubleshooting

### Common Issues

1. **"Invalid redirect_uri" error**
   - Ensure the redirect URI in your OAuth2 provider settings matches exactly
   - Check for trailing slashes or http/https mismatches

2. **"Invalid client_id" or "Invalid client_secret"**
   - Verify credentials are correct
   - Check for extra whitespace in configuration

3. **Login loop**
   - Clear browser cookies
   - Check application logs for authentication errors

## Next Steps

To extend the OAuth2 implementation:

1. **Add more providers** - Add configuration for Facebook, Twitter, etc.
2. **Store user data** - Create a User entity and save OAuth2 user info
3. **Role-based access** - Add authorities based on user attributes
4. **Account linking** - Allow users to link multiple OAuth2 accounts
5. **Custom claims** - Extract and use additional user information from providers
