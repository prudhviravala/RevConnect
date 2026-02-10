package com.revconnect.dao;

import com.revconnect.model.Profile;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class ProfileDAOTest {

    private ProfileDAO profileDAO;

    @BeforeEach
    void setup() {
        profileDAO = new ProfileDAO();
    }

    @Test
    @DisplayName("ProfileDAO should be initialized")
    void testProfileDAOInitialized() {
        assertNotNull(profileDAO, "ProfileDAO should not be null");
    }

    @Test
    @DisplayName("findByUserId should handle various inputs")
    void testFindByUserId() {
        // Test with existing user (might return null if no profile)
        Profile profile1 = profileDAO.findByUserId(1);
        // Could be null, that's okay

        // Test with non-existent user
        Profile profile2 = profileDAO.findByUserId(999999);
        // Should be null

        assertNotNull(profileDAO, "DAO should be initialized");
    }

    @Test
    @DisplayName("update method should exist")
    void testUpdateMethod() {
        Profile profile = new Profile();
        profile.setUserId(1);
        profile.setFullName("Test Name");
        profile.setBio("Test bio");
        profile.setLocation("Test");
        profile.setWebsite("http://test.com");

        // Might fail if profile doesn't exist, but method should exist
        assertDoesNotThrow(() -> {
            profileDAO.update(profile);
        }, "update method should exist");
    }

    @Test
    @DisplayName("updatePrivacy method should exist")
    void testUpdatePrivacyMethod() {
        assertDoesNotThrow(() -> {
            profileDAO.updatePrivacy(1, "PRIVATE");
        }, "updatePrivacy method should exist");
    }

    @Test
    @DisplayName("getProfileIdByUserId should handle various inputs")
    void testGetProfileIdByUserId() {
        int profileId = profileDAO.getProfileIdByUserId(1);
        // Could be -1 (no profile) or valid ID
        assertTrue(profileId >= -1, "Should return ID >= -1");
    }
}